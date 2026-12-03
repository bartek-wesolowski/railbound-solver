package solver

import model.Board
import model.Car
import model.CarPosition
import model.Direction
import model.ModifiableTile
import model.Position
import model.Stop
import model.Tile
import model.ToggleableFork
import model.Tunnel
import java.util.BitSet

/** Per-solve route bounds that relax timing, collisions, and future track choices. */
internal class RoutePruner(board: Board) {
    private val columns = board.columns
    private val exitRoutes: Routes
    private val passengerRoutesByCar: Map<Int, List<PassengerRoutes>>
    private val unreachablePassengers: Array<List<PassengerRoutes>?>
    private val passengersWithMandatoryCells: Array<List<PassengerRoutes>?>
    private val mandatoryCells = BitSet(board.rows * columns)
    private val maximumMandatoryCells: Int

    init {
        val graph = RouteGraph(board)
        exitRoutes = Routes(graph.reachableFrom(graph.exits))
        val passengerRoutes = graph.passengers.map { (platform, stops) ->
            val reachable = graph.reachableFrom(stops, exitReachability = exitRoutes.reachable)
            PassengerRoutes((board[platform] as Tile.Platform).number, platform, stops, Routes(reachable))
        }
        passengerRoutesByCar = passengerRoutes.groupBy { it.carNumber }
        unreachablePassengers = Array(graph.nodeCount) { node ->
            if (exitRoutes.reachable[node]) {
                passengerRoutes.filter { !it.routes.reachable[node] }.takeIf { it.isNotEmpty() }
            } else {
                null
            }
        }

        val allMandatoryCells = BitSet(board.rows * columns)
        // A cell is mandatory when removing all its headings disconnects a route.
        for (cell in graph.optionalCells) {
            val exitsWithoutCell = graph.reachableFrom(graph.exits, forbiddenCell = cell)
            if (exitRoutes.recordMandatoryCell(cell, exitsWithoutCell)) allMandatoryCells.set(cell)
            for (passenger in passengerRoutes) {
                // Reaching a stop only counts if the car can still reach an exit afterward.
                val throughStopWithoutCell = graph.reachableFrom(passenger.stops, cell, exitsWithoutCell)
                if (passenger.routes.recordMandatoryCell(cell, throughStopWithoutCell)) allMandatoryCells.set(cell)
            }
        }
        maximumMandatoryCells = allMandatoryCells.cardinality()
        passengersWithMandatoryCells = Array(graph.nodeCount) { node ->
            passengerRoutes.filter { it.routes.mandatory[node] != null }.takeIf { it.isNotEmpty() }
        }
    }

    fun canMoveTo(carNumber: Int, position: CarPosition, board: Board): Boolean {
        val node = nodeIndex(position.row * columns + position.column, position.direction)
        if (!exitRoutes.reachable[node]) return false
        val unreachable = unreachablePassengers[node] ?: return true
        return unreachable.none { it.carNumber == carNumber && it.isWaiting(board) }
    }

    fun canFinishCar(carNumber: Int, board: Board): Boolean =
        passengerRoutesByCar[carNumber]?.none { it.isWaiting(board) } ?: true

    fun hasEnoughTrack(state: SolverState): Boolean {
        val spareTracks = (state.tracks - state.requiredTilesRemaining.size).coerceAtLeast(0)
        if (spareTracks >= maximumMandatoryCells) return true

        mandatoryCells.clear()
        for (index in 0 until state.activeCars.size) {
            val car = state.activeCars[index]
            val node = nodeIndex(car.row * columns + car.column, car.direction)
            exitRoutes.mandatory[node]?.let { mandatoryCells.or(it) }
            passengersWithMandatoryCells[node]?.forEach { passenger ->
                if (passenger.carNumber == car.number && passenger.isWaiting(state.board)) {
                    passenger.routes.mandatory[node]?.let { mandatoryCells.or(it) }
                }
            }
        }

        // A cell shared by several routes needs a single piece of track.
        if (mandatoryCells.cardinality() <= spareTracks) return true
        var emptyCellsRequired = 0
        var cell = mandatoryCells.nextSetBit(0)
        while (cell >= 0) {
            if (state.board[cell / columns, cell % columns] is Tile.Empty && ++emptyCellsRequired > spareTracks) {
                return false
            }
            cell = mandatoryCells.nextSetBit(cell + 1)
        }
        return true
    }

    private class Routes(val reachable: BooleanArray) {
        val mandatory = arrayOfNulls<BitSet>(reachable.size)

        fun recordMandatoryCell(cell: Int, reachableWithoutCell: BooleanArray): Boolean {
            var recorded = false
            for (node in reachable.indices) {
                // A car's current cell already has track.
                if (node / directions.size != cell && reachable[node] && !reachableWithoutCell[node]) {
                    val cells = mandatory[node] ?: BitSet().also { mandatory[node] = it }
                    cells.set(cell)
                    recorded = true
                }
            }
            return recorded
        }
    }

    private class PassengerRoutes(
        val carNumber: Int,
        private val platform: Position,
        val stops: List<Int>,
        val routes: Routes,
    ) {
        fun isWaiting(board: Board): Boolean = (board[platform] as Tile.Platform).isFull
    }

    private class RouteGraph(private val board: Board) {
        val nodeCount = board.rows * board.columns * directions.size
        val exits = mutableListOf<Int>()
        val optionalCells = mutableListOf<Int>()
        val passengers = mutableMapOf<Position, MutableList<Int>>()
        private val predecessors = Array(nodeCount) { mutableListOf<Int>() }
        private val queue = IntArray(nodeCount)

        init {
            for (row in 0 until board.rows) {
                for (column in 0 until board.columns) {
                    addCell(row, column)
                }
            }
        }

        private fun addCell(row: Int, column: Int) {
            val cell = row * board.columns + column
            val tile = board[row, column]
            if (tile is Tile.Obstacle || tile is Tile.Platform) return

            if (tile is Tile.Empty && Position(row, column) !in board.requiredTiles) optionalCells.add(cell)
            val alternate = (tile as? ToggleableFork)?.toggled()
            val platform = if (tile is Stop) board.getPlatformPosition(tile) else null
            for (direction in directions) {
                val node = nodeIndex(cell, direction)
                val position = CarPosition(row, column, direction)
                when (tile) {
                    Tile.Empty, is ModifiableTile -> {
                        // Future placements and upgrades can take any non-reversing direction.
                        addEdge(node, position.moveForward())
                        addEdge(node, position.turnLeft())
                        addEdge(node, position.turnRight())
                    }
                    Tile.EndingTrack -> if (direction in tile.incomingDirections) exits.add(node)
                    else -> {
                        if (direction in tile.incomingDirections) {
                            if (platform != null && (board[platform] as Tile.Platform).isFull) {
                                passengers.getOrPut(platform) { mutableListOf() }.add(node)
                            }
                            // Waiting adds no routes. Treat barriers as open.
                            if (tile !is Tunnel || position in board.tunnelExits) {
                                addEdge(node, tile.getNextPosition(Car(0, position), board.tunnelExits, null))
                            }
                        }
                        if (alternate != null && direction in alternate.incomingDirections) {
                            addEdge(node, alternate.getNextPosition(Car(0, position), board.tunnelExits, null))
                        }
                    }
                }
            }
        }

        private fun addEdge(from: Int, to: CarPosition) {
            if (to.row in 0 until board.rows && to.column in 0 until board.columns) {
                val node = nodeIndex(to.row * board.columns + to.column, to.direction)
                predecessors[node].add(from)
            }
        }

        fun reachableFrom(
            targets: List<Int>,
            forbiddenCell: Int = -1,
            exitReachability: BooleanArray? = null,
        ): BooleanArray {
            val reachable = BooleanArray(nodeCount)
            var head = 0
            var tail = 0
            for (target in targets) {
                if (target / directions.size != forbiddenCell && exitReachability?.get(target) != false) {
                    reachable[target] = true
                    queue[tail++] = target
                }
            }
            while (head < tail) {
                for (previous in predecessors[queue[head++]]) {
                    if (!reachable[previous] && previous / directions.size != forbiddenCell) {
                        reachable[previous] = true
                        queue[tail++] = previous
                    }
                }
            }
            return reachable
        }
    }

    private companion object {
        val directions = Direction.entries

        fun nodeIndex(cell: Int, direction: Direction) = cell * directions.size + direction.ordinal
    }
}
