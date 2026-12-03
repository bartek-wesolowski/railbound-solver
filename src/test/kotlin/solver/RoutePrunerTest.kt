package solver

import model.Action.TakePassenger
import model.Board.Companion.buildBoard
import model.Board.Companion.row
import model.Car
import model.CarColor.RED
import model.CarPosition
import model.Cars
import model.Direction.LEFT
import model.Direction.RIGHT
import model.Level
import model.Position
import model.Tile
import model.Tile.BaseHorizontalTrack.FixedHorizontalTrack
import model.Tile.BaseHorizontalTrack.HorizontalStop
import model.Tile.BaseHorizontalTrack.HorizontalTrack
import model.Tile.Empty
import model.Tile.EndingTrack
import model.Tile.Platform.UpPlatform
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RoutePrunerTest {
    @Test
    fun countsSharedTrackOnceAndCreditsPiecesAlreadyPlaced() {
        val board = buildBoard {
            row(*Array<Tile>(70) { column ->
                when (column) {
                    65 -> Empty
                    69 -> EndingTrack
                    else -> FixedHorizontalTrack
                }
            })
        }
        val cars = Cars(Car(1, CarPosition(0, 1, RIGHT)), Car(2, CarPosition(0, 0, RIGHT)))
        val level = Level("Shared corridor", board, RED, cars, tracks = 1)
        val state = Solver().getSolverStates(level).first()
        val pruner = RoutePruner(board)

        assertTrue(pruner.hasEnoughTrack(state))
        assertFalse(pruner.hasEnoughTrack(state.copy(tracks = 0)))

        val builtBoard = board.tryInsert(0, 65, HorizontalTrack, emptyMap()).single()
        assertTrue(pruner.hasEnoughTrack(state.copy(board = builtBoard, tracks = 0)))
        assertFalse(pruner.canMoveTo(1, CarPosition(0, 1, LEFT), board))
    }

    @Test
    fun onlyRequiresThePassengersStillWaitingForThisCar() {
        val board = buildBoard {
            row(FixedHorizontalTrack, HorizontalStop(1), FixedHorizontalTrack, EndingTrack)
            row(Empty, UpPlatform(1, isFull = true), Empty, Empty)
        }
        val pruner = RoutePruner(board)
        val beyondStop = CarPosition(0, 2, RIGHT)
        val afterPickup = board.withAppliedActions(listOf(TakePassenger(1, Position(1, 1))))

        assertFalse(pruner.canMoveTo(1, beyondStop, board))
        assertTrue(pruner.canMoveTo(2, beyondStop, board))
        assertTrue(pruner.canMoveTo(1, beyondStop, afterPickup))
        assertFalse(pruner.canFinishCar(1, board))
        assertTrue(pruner.canFinishCar(1, afterPickup))
    }
}
