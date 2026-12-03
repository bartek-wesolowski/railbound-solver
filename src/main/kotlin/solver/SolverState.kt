package solver

import kotlinx.collections.immutable.PersistentMap
import kotlinx.collections.immutable.PersistentSet
import kotlinx.collections.immutable.persistentSetOf
import model.Board
import model.Breadcrumb
import model.CarPosition
import model.Cars
import model.Color
import model.Direction
import model.Position
import model.Tile
import java.util.EnumSet

data class SolverState(
    val board: Board,
    val activeCars: Cars,
    val tracks: Int,
    val expectedCar: Int,
    val traverseDirections: PersistentMap<Position, EnumSet<Direction>>,
    val enterTiles: Map<Position, Tile>,
    val getInProgress: GetInProgress,
    val toggledColors: EnumSet<Color>,
    val toggledForks: PersistentSet<Position>,
    val requiredTilesRemaining: PersistentSet<Position>,
    val breadcrumbs: PersistentSet<Breadcrumb>,
    val carBreadcrumbs: CarBreadcrumbs,
    val blockedTrolleyEntries: PersistentSet<CarPosition> = persistentSetOf(),
) {
    fun createBreadcrumb() = Breadcrumb(activeCars, toggledColors, toggledForks, getInProgress)
}
