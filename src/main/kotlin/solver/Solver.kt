package solver

import kotlinx.collections.immutable.PersistentMap
import kotlinx.collections.immutable.PersistentSet
import kotlinx.collections.immutable.minus
import kotlinx.collections.immutable.persistentHashMapOf
import kotlinx.collections.immutable.persistentSetOf
import kotlinx.collections.immutable.toPersistentSet
import model.Action
import model.Action.ToggleColor
import model.Action.ToggleFork
import model.Barrier
import model.Board
import model.Breadcrumb
import model.Car
import model.CarPosition
import model.Cars
import model.Color
import model.Direction
import model.Direction.DOWN
import model.Direction.LEFT
import model.Direction.RIGHT
import model.Direction.UP
import model.HasAction
import model.Level
import model.ModifiableTile
import model.Position
import model.StraightTrack
import model.Tile
import model.Tile.BaseHorizontalTrack.HorizontalTrack
import model.Tile.BaseVerticalTrack.VerticalTrack
import model.Tile.Empty
import model.Tile.EndingTrack
import model.Tile.Fork
import model.Tile.Obstacle
import model.Tile.Platform
import model.Tile.Turn
import model.Tile.Turn.BaseDownLeftTurn.DownLeftTurn
import model.Tile.Turn.BaseDownRightTurn.DownRightTurn
import model.Tile.Turn.BaseUpLeftTurn.UpLeftTurn
import model.Tile.Turn.BaseUpRightTurn.UpRightTurn
import model.ToggleableFork
import model.Tunnel
import java.util.EnumSet

class Solver {
    fun findSolutions(level: Level): Set<Board> {
        val solutions = mutableSetOf<Board>()
        visitSolutions(level) { solutions.add(it) }
        return solutions
    }

    /** Returns the first valid board in depth-first search order, or null if none exists. */
    fun findFirstSolution(level: Level): Board? {
        visitSolutions(level) { return it }
        return null
    }

    private inline fun visitSolutions(level: Level, visit: (Board) -> Unit) {
        val initialState = level.initialState()
        val routePruner = RoutePruner(level.board)
        if (!routePruner.hasEnoughTrack(initialState)) return

        val statesToCheck = arrayListOf(initialState)
        val firstMoves = ArrayList<PartialSolverState>()
        val nextMoves = ArrayList<PartialSolverState>()
        val visited = if (level.cars.any { it.isTrolley }) HashSet<SolverState>() else null
        while (statesToCheck.isNotEmpty()) {
            val state = statesToCheck.removeLast()
            if (visited?.add(state) == false) continue
            if (state.activeCars.none { !it.isTrolley }) {
                if (state.board.isAllPlatformsEmpty()) {
                    visit(level.board.merge(state.board))
                }
                continue
            }
            state.addNextStates(level.board.hasToggleableForks, visited != null, statesToCheck, firstMoves, nextMoves, routePruner)
        }
    }

    fun getSolverStates(level: Level): Sequence<SolverState> = sequence {
        val statesToCheck = arrayListOf(level.initialState())
        val firstMoves = ArrayList<PartialSolverState>()
        val nextMoves = ArrayList<PartialSolverState>()
        val visited = if (level.cars.any { it.isTrolley }) HashSet<SolverState>() else null
        while (statesToCheck.isNotEmpty()) {
            val state = statesToCheck.removeLast()
            if (visited?.add(state) == false) continue
            yield(state)
            if (state.activeCars.any { !it.isTrolley }) {
                state.addNextStates(level.board.hasToggleableForks, visited != null, statesToCheck, firstMoves, nextMoves)
            }
        }
    }

    private fun Level.initialState() = SolverState(
        board = board,
        activeCars = cars,
        tracks = tracks,
        expectedCar = 1,
        traverseDirections = persistentHashMapOf(),
        enterTiles = emptyMap(),
        getInProgress = GetInProgress(cars),
        toggledColors = EnumSet.noneOf(Color::class.java),
        toggledForks = persistentSetOf(),
        requiredTilesRemaining = board.requiredTiles,
        breadcrumbs = persistentSetOf(),
        carBreadcrumbs = CarBreadcrumbs(cars, board.rows, board.columns),
    )

    private fun SolverState.addNextStates(
        hasToggleableForks: Boolean,
        hasTrolleys: Boolean,
        statesToCheck: ArrayList<SolverState>,
        firstMoves: ArrayList<PartialSolverState>,
        nextMoves: ArrayList<PartialSolverState>,
        routePruner: RoutePruner? = null,
    ) {
        val occupiedEnterTiles = if (enterTiles.isEmpty()) {
            enterTiles
        } else {
            val carPositions = activeCars.map { it.position.asPosition() }
            enterTiles.filterKeys { it in carPositions }
        }
        addMoves(
            partialState = PartialSolverState(
                state = this,
                actions = emptyList(),
                enterTiles = occupiedEnterTiles,
            ),
            carIndex = 0,
            moves = firstMoves,
            routePruner = routePruner,
            hasTrolleys = hasTrolleys,
        )
        var partialStates = firstMoves
        var updatedPartialStates = nextMoves
        for (carIndex in 1..activeCars.lastIndex) {
            if (partialStates.isEmpty()) return
            val car = activeCars[carIndex]
            for (partialState in partialStates) {
                val remainingCars = partialState.state.activeCars
                val adjustedCarIndex = if (remainingCars.size == activeCars.size) {
                    carIndex
                } else {
                    remainingCars.indexOfNumber(car.number)
                }
                addMoves(partialState, adjustedCarIndex, updatedPartialStates, routePruner, hasTrolleys)
            }
            partialStates.clear()
            val previousMoves = partialStates
            partialStates = updatedPartialStates
            updatedPartialStates = previousMoves
        }
        if (partialStates.isEmpty()) return

        val nextBreadcrumbs = if (hasToggleableForks && !hasTrolleys) {
            breadcrumbs.adding(createBreadcrumb())
        } else {
            breadcrumbs
        }
        for (partialState in partialStates) {
            val state = partialState.state
            if (state.tracks != tracks && routePruner?.hasEnoughTrack(state) == false) continue
            val actions = partialState.actions
            val getInProgress = state.getInProgress.update(actions)
            val toggledColors = state.toggledColors.withUpdatedToggledColors(actions)
            val toggledForks = state.toggledForks.withUpdatedToggledForks(actions)
            val repeats = if (hasTrolleys) {
                // A trolley can revisit its route with different gate states or different traffic.
                // The search checks complete configurations for repeats in this case.
                false
            } else if (hasToggleableForks) {
                Breadcrumb(state.activeCars, toggledColors, toggledForks, getInProgress) in breadcrumbs
            } else {
                state.activeCars == activeCars && getInProgress == this.getInProgress &&
                    toggledColors == this.toggledColors && toggledForks == this.toggledForks
            }
            if (repeats) continue

            statesToCheck.add(
                state.copy(
                    board = state.board.withAppliedActions(actions),
                    enterTiles = partialState.enterTiles,
                    getInProgress = getInProgress,
                    toggledColors = toggledColors,
                    toggledForks = toggledForks,
                    breadcrumbs = nextBreadcrumbs,
                )
            )
        }
        partialStates.clear()
    }

    private fun SolverState.hasCollision(
        remainingCars: Cars,
        carIndex: Int,
        car: Car,
        destination: CarPosition,
    ): Boolean {
        val initialTile = board[car.row, car.column]
        var originalIndex = 0
        for (otherIndex in 0 until carIndex) {
            val other = remainingCars[otherIndex]
            if (other.row == destination.row && other.column == destination.column) return true

            // Cars that reached an ending track earlier in the tick are absent from remainingCars.
            while (activeCars[originalIndex].number != other.number) originalIndex++
            val initialOther = activeCars[originalIndex++]
            if (car.isTrolley || other.isTrolley) {
                val exit = board.tunnelExits[car.position]?.asPosition()
                val otherExit = board.tunnelExits[initialOther.position]?.asPosition()
                val destinationCell = destination.asPosition()
                val otherCell = other.position.asPosition()
                if (exit == otherCell || otherExit == destinationCell) return true
                if (exit == initialOther.position.asPosition() && otherExit != null) return true
                if (initialOther.position.asPosition() == destinationCell && car.position.asPosition() == otherCell) return true
                continue
            }
            val initialOtherTile = board[initialOther.row, initialOther.column]
            if (initialTile is Tunnel) {
                if (initialOtherTile is Tunnel && initialTile.color == initialOtherTile.color) return true
                val otherTile = board[other.row, other.column]
                if (otherTile is Tunnel && initialTile.color == otherTile.color && initialTile != otherTile) return true
            } else if (initialOtherTile is Tunnel) {
                val destinationTile = board[destination.row, destination.column]
                if (destinationTile is Tunnel && initialOtherTile.color == destinationTile.color &&
                    initialOtherTile != destinationTile
                ) return true
            } else if (
                initialOther.row == destination.row && initialOther.column == destination.column &&
                car.row == other.row && car.column == other.column
            ) {
                return true
            }
        }
        return false
    }

    private fun EnumSet<Color>.withUpdatedToggledColors(actions: List<Action>): EnumSet<Color> {
        if (actions.count { it is ToggleColor } == 0) return this
        return if (isEmpty()) {
            EnumSet.noneOf(Color::class.java)
        } else {
            EnumSet.copyOf(this)
        }.apply {
            actions.forEach { action ->
                if (action is ToggleColor) {
                    if (action.color in this) {
                        remove(action.color)
                    } else {
                        add(action.color)
                    }
                }
            }
        }
    }

    private fun PersistentSet<Position>.withUpdatedToggledForks(actions: List<Action>): PersistentSet<Position> {
        if (actions.count { it is ToggleFork } == 0) return this
        return HashSet(this).apply {
            actions.forEach { action ->
                if (action is ToggleFork) {
                    val position = Position(action.row, action.column)
                    if (position in this) {
                        remove(position)
                    } else {
                        add(position)
                    }
                }
            }
        }.toPersistentSet()
    }

    private fun SolverState.addMoves(
        partialState: PartialSolverState,
        carIndex: Int,
        moves: ArrayList<PartialSolverState>,
        routePruner: RoutePruner?,
        hasTrolleys: Boolean,
    ) {
        val state = partialState.state
        val car = state.activeCars[carIndex]
        val tileOnEntry = if (state.enterTiles.isEmpty()) null else state.enterTiles[car.position.asPosition()]
        val tile = tileOnEntry ?: state.board[car.row, car.column]
        val boarding = if (car.isTrolley) null else state.getInProgress[car.number]
        val destination = tile.getNextPosition(car, state.board.tunnelExits, boarding)
        val (row, column, direction) = destination
        if (row !in 0 until state.board.rows || column !in 0 until state.board.columns) {
            if (car.isTrolley) addStoppedTrolley(partialState, carIndex, car, moves)
            return
        }
        val changesPosition = car.position != destination
        if (!hasTrolleys && changesPosition && state.carBreadcrumbs.contains(car.number, destination)) return

        val newTile = state.board[row, column]
        if (car.isTrolley && direction !in newTile.incomingDirections) {
            // Later placements must preserve the disconnection that made this trolley stop.
            val blockedEntry = destination.takeIf { newTile == Empty || newTile is ModifiableTile }
            addStoppedTrolley(partialState, carIndex, car, moves, blockedEntry)
        }
        if (newTile is Obstacle || newTile is Platform) return
        if (newTile is EndingTrack) {
            // A car disappears as soon as it finishes, so it cannot collide this tick.
            if (!car.isTrolley && direction in newTile.incomingDirections && state.expectedCar == car.number &&
                routePruner?.canFinishCar(car.number, state.board) != false
            ) {
                moves.add(
                    partialState.copy(
                        state = state.copy(
                            activeCars = state.activeCars.removeAt(carIndex),
                            expectedCar = state.expectedCar + 1,
                        ),
                    ),
                )
            }
            return
        }

        val waitsAtBarrier = newTile is Barrier && !newTile.open
        if (!car.isTrolley && changesPosition && !waitsAtBarrier &&
            routePruner?.canMoveTo(car.number, destination, state.board) == false
        ) return
        if (waitsAtBarrier) {
            if (direction in newTile.incomingDirections) {
                if (car.isTrolley) {
                    addStoppedTrolley(partialState, carIndex, car, moves)
                } else if (!hasCollision(state.activeCars, carIndex, car, car.position)) {
                    moves.add(partialState)
                }
            }
            return
        }
        if (carIndex > 0 && hasCollision(state.activeCars, carIndex, car, destination)) return

        when (newTile) {
            Empty -> {
                if (state.tracks <= 0) return
                val position = destination.asPosition()
                val remaining = state.requiredTilesRemaining
                val isRequired = position in remaining
                if (!isRequired && state.tracks <= remaining.size) return

                val movedCar = car.copy(position = destination)
                for (tileToInsert in availableTilesByDirection.getValue(direction)) {
                    val boards = state.tryPlaceTrack(tileToInsert, movedCar)
                    if (boards.isEmpty()) continue

                    val activeCars = state.activeCars.withNewCarPosition(carIndex, destination)
                    val carBreadcrumbs = state.recordCarPosition(car, destination, hasTrolleys)
                    val traverseDirections = if (tileToInsert is VerticalTrack || tileToInsert is HorizontalTrack) {
                        state.traverseDirections.with(position, direction)
                    } else {
                        state.traverseDirections
                    }
                    val requiredTilesRemaining = if (isRequired) remaining.minus(position) else remaining
                    for (updatedBoard in boards) {
                        moves.add(
                            partialState.copy(
                                state = state.copy(
                                    board = updatedBoard,
                                    activeCars = activeCars,
                                    tracks = state.tracks - 1,
                                    traverseDirections = traverseDirections,
                                    requiredTilesRemaining = requiredTilesRemaining,
                                    carBreadcrumbs = carBreadcrumbs,
                                ),
                            ),
                        )
                    }
                }
            }

            is StraightTrack, is Turn, is Fork -> {
                if (direction in newTile.incomingDirections) {
                    if (!hasTrolleys && newTile is Fork && partialState.isCarCycleOnFork(newTile, car.copy(position = destination))) {
                        return
                    }
                    val traverseDirections = if (newTile is VerticalTrack || newTile is HorizontalTrack) {
                        state.traverseDirections.with(destination.asPosition(), direction)
                    } else {
                        state.traverseDirections
                    }
                    val carBreadcrumbs = when {
                        !hasTrolleys && newTile is ToggleableFork -> state.carBreadcrumbs.reset(car.number)
                        else -> state.recordCarPosition(car, destination, hasTrolleys)
                    }
                    val enterTiles = if (newTile is ToggleableFork) {
                        partialState.enterTiles + (destination.asPosition() to newTile)
                    } else {
                        partialState.enterTiles
                    }
                    val action = if (newTile is HasAction) {
                        newTile.getAction(state.board, car.copy(position = destination))
                    } else {
                        null
                    }
                    moves.add(
                        partialState.copy(
                            state = state.copy(
                                activeCars = state.activeCars.withNewCarPosition(carIndex, destination),
                                traverseDirections = traverseDirections,
                                carBreadcrumbs = carBreadcrumbs,
                            ),
                            actions = if (action == null) partialState.actions else partialState.actions + action,
                            enterTiles = enterTiles,
                        ),
                    )
                }
                if (newTile is ModifiableTile) {
                    val modifications = newTile.getPossibleModifications(
                        direction,
                        state.traverseDirections[destination.asPosition()] ?: noTraverseDirections,
                    )
                    if (modifications.isEmpty()) return
                    val movedCar = car.copy(position = destination)
                    for (modifiedTile in modifications) {
                        if (!hasTrolleys && partialState.isCarCycleOnFork(modifiedTile, movedCar)) continue
                        val boards = state.tryPlaceTrack(modifiedTile, movedCar)
                        if (boards.isEmpty()) continue
                        val activeCars = state.activeCars.withNewCarPosition(carIndex, destination)
                        val carBreadcrumbs = state.recordCarPosition(car, destination, hasTrolleys)
                        for (updatedBoard in boards) {
                            moves.add(
                                partialState.copy(
                                    state = state.copy(
                                        board = updatedBoard,
                                        activeCars = activeCars,
                                        carBreadcrumbs = carBreadcrumbs,
                                    ),
                                ),
                            )
                        }
                    }
                }
            }

            is Tunnel -> if (direction in newTile.incomingDirections) {
                moves.add(
                    partialState.copy(
                        state = state.copy(
                            activeCars = state.activeCars.withNewCarPosition(carIndex, destination),
                            carBreadcrumbs = state.recordCarPosition(car, destination, hasTrolleys),
                        ),
                    ),
                )
            }

            Obstacle, is Platform, EndingTrack -> Unit
        }
    }

    private fun SolverState.addStoppedTrolley(
        partialState: PartialSolverState,
        carIndex: Int,
        car: Car,
        moves: ArrayList<PartialSolverState>,
        blockedEntry: CarPosition? = null,
    ) {
        val state = partialState.state
        // A dead end at the far side of a tunnel leaves the trolley at its exit.
        val stop = state.board.tunnelExits[car.position] ?: car.position
        if (carIndex > 0 && hasCollision(state.activeCars, carIndex, car, stop)) return
        val cars = if (stop == car.position) state.activeCars else state.activeCars.withNewCarPosition(carIndex, stop)
        val blockedEntries = if (blockedEntry == null) {
            state.blockedTrolleyEntries
        } else {
            state.blockedTrolleyEntries.adding(blockedEntry)
        }
        moves.add(partialState.copy(state = state.copy(activeCars = cars, blockedTrolleyEntries = blockedEntries)))
    }

    private fun SolverState.tryPlaceTrack(tile: Tile, movedCar: Car): List<Board> {
        val deadEndConnection = if (movedCar.isTrolley) {
            tile.getNextPosition(movedCar, emptyMap(), null).direction.opposite()
        } else {
            null
        }
        val boards = board.tryInsert(movedCar.row, movedCar.column, tile, traverseDirections, deadEndConnection)
        if (blockedTrolleyEntries.isEmpty()) return boards
        return boards.filter { updatedBoard ->
            blockedTrolleyEntries.none { it.direction in updatedBoard[it.row, it.column].incomingDirections }
        }
    }

    private fun SolverState.recordCarPosition(car: Car, destination: CarPosition, hasTrolleys: Boolean): CarBreadcrumbs =
        if (hasTrolleys) carBreadcrumbs else carBreadcrumbs.plus(car.number, destination)

    private fun PersistentMap<Position, EnumSet<Direction>>.with(
        position: Position,
        direction: Direction,
    ): PersistentMap<Position, EnumSet<Direction>> {
        val directions = this[position] ?: noTraverseDirections
        if (direction in directions) return this
        val newDirections = EnumSet.copyOf(directions).apply { add(direction) }
        return putting(position, newDirections)
    }

    private fun PartialSolverState.isCarCycleOnFork(tile: Tile, car: Car): Boolean {
        if (tile is Fork && tile !is ToggleableFork) {
            val nextPosition = tile.getNextPosition(car, emptyMap(), null)
            for (direction in tile.incomingDirections) {
                if (direction == car.direction) continue
                val nextPosition2 = tile.getNextPosition(
                    car.copy(position = car.position.copy(direction = direction)),
                    emptyMap(),
                    null
                )
                if (nextPosition2 == nextPosition && state.carBreadcrumbs.contains(
                        car.number,
                        car.position.copy(direction = direction)
                    )
                ) {
                    return true
                }
            }
        }
        return false
    }

    companion object {
        private val availableTilesByDirection = mapOf<Direction, Set<Tile>>(
            LEFT to setOf(HorizontalTrack, UpRightTurn, DownRightTurn),
            RIGHT to setOf(HorizontalTrack, UpLeftTurn, DownLeftTurn),
            UP to setOf(VerticalTrack, DownLeftTurn, DownRightTurn),
            DOWN to setOf(VerticalTrack, UpLeftTurn, UpRightTurn),
        )

        private val noTraverseDirections = EnumSet.noneOf(Direction::class.java)
    }
}

