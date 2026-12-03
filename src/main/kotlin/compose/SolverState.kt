package compose

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.persistentHashMapOf
import kotlinx.collections.immutable.persistentSetOf
import model.CarColor
import model.Color
import model.Levels
import solver.CarBreadcrumbs
import solver.GetInProgress
import solver.SolverState
import java.util.EnumSet

@Composable
fun SolverState(
    state: SolverState,
    carColor: CarColor,
    tileSize: Dp,
    modifier: Modifier = Modifier,
) {
    Box(modifier) {
        Board(state.board, tileSize)
        Cars(state.activeCars, carColor, tileSize)
        // uncomment to show traverse directions
//        for ((position, directions) in state.traverseDirections) {
//            Text(
//                directions.toString(),
//                Modifier.offset(
//                    x = tileSize * position.column,
//                    y = tileSize * position.row
//                )
//            )
//        }
    }
}

@Preview
@Composable
private fun SolverStatePreview() {
    val level = Levels.World1.level1_11A
    SolverState(
        state = SolverState(
            board = level.board,
            activeCars = level.cars,
            tracks = 1,
            expectedCar = 1,
            traverseDirections = persistentHashMapOf(),
            enterTiles = emptyMap(),
            getInProgress = GetInProgress(level.cars),
            toggledColors = EnumSet.noneOf(Color::class.java),
            toggledForks = persistentSetOf(),
            requiredTilesRemaining = persistentSetOf(),
            breadcrumbs = persistentSetOf(),
            carBreadcrumbs = CarBreadcrumbs(level.cars, level.board.rows, level.board.columns),
        ),
        carColor = CarColor.RED,
        tileSize = 100.dp
    )
}
