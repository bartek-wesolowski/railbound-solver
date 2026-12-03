package solver

import model.Board.Companion.buildBoard
import model.Board.Companion.row
import model.Car
import model.CarColor.RED
import model.CarPosition
import model.Cars
import model.Color.ORANGE
import model.Direction.LEFT
import model.Direction.RIGHT
import model.Level
import model.Levels
import model.Tile.BaseHorizontalTrack.FixedHorizontalTrack
import model.Tile.BaseHorizontalTrack.HorizontalBarrier
import model.Tile.BaseHorizontalTrack.HorizontalStop
import model.Tile.BaseHorizontalTrack.HorizontalTrack
import model.Tile.Empty
import model.Tile.EndingTrack
import model.Tile.Platform.UpPlatform
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class SolverRulesTest {
    private val solver = Solver()

    @Test
    fun fillsTheGapWhenTheTrackBudgetAllowsIt() {
        val board = buildBoard { row(FixedHorizontalTrack, Empty, EndingTrack) }
        val solution = buildBoard { row(FixedHorizontalTrack, HorizontalTrack, EndingTrack) }
        val level = Level("Single gap", board, RED, Cars(Car(1, CarPosition(0, 0, RIGHT))), tracks = 1)

        assertEquals(setOf(solution), solver.findSolutions(level))
        assertTrue(solver.findSolutions(level.copy(tracks = 0)).isEmpty())
        assertNull(solver.findFirstSolution(level.copy(tracks = 0)))
    }

    @Test
    fun returnsTheFirstValidBoardInSearchOrder() {
        val level = Levels.World1.level1_13A
        val firstCompletedState = solver.getSolverStates(level).first {
            it.activeCars.isEmpty() && it.board.isAllPlatformsEmpty()
        }

        assertTrue(solver.findSolutions(level).size > 1)
        assertEquals(level.board.merge(firstCompletedState.board), solver.findFirstSolution(level))
    }

    @Test
    fun requiresCarsToFinishInNumberOrder() {
        val board = buildBoard { row(FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack) }
        val leading = CarPosition(0, 1, RIGHT)
        val trailing = CarPosition(0, 0, RIGHT)
        val level = Level("Finish order", board, RED, Cars(Car(1, leading), Car(2, trailing)), tracks = 0)

        assertEquals(setOf(board), solver.findSolutions(level))
        assertTrue(solver.findSolutions(level.copy(cars = Cars(Car(1, trailing), Car(2, leading)))).isEmpty())
    }

    @ParameterizedTest(name = "Second car starts in column {0}")
    @ValueSource(ints = [1, 2])
    fun rejectsHeadOnCollisionsIncludingPositionSwaps(secondCarColumn: Int) {
        val board = buildBoard { row(FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack) }
        val cars = Cars(Car(1, CarPosition(0, 0, RIGHT)), Car(2, CarPosition(0, secondCarColumn, LEFT)))
        val level = Level("Head-on collision", board, RED, cars, tracks = 0)

        assertEquals(cars, solver.getSolverStates(level).single().activeCars)
    }

    @Test
    fun rejectsCollisionsWithCarsWaitingAtClosedBarriers() {
        val board = buildBoard {
            row(FixedHorizontalTrack, FixedHorizontalTrack, HorizontalBarrier(ORANGE, open = false), EndingTrack)
        }
        val cars = Cars(Car(1, CarPosition(0, 0, RIGHT)), Car(2, CarPosition(0, 1, RIGHT)))
        val level = Level("Closed barrier collision", board, RED, cars, tracks = 0)

        assertEquals(cars, solver.getSolverStates(level).single().activeCars)
    }

    @Test
    fun requiresEveryPassengerToBoardBeforeAcceptingASolution() {
        val cars = Cars(Car(1, CarPosition(0, 0, RIGHT)))
        val matchingStop = buildBoard {
            row(FixedHorizontalTrack, HorizontalStop(1), EndingTrack)
            row(Empty, UpPlatform(1, isFull = true), Empty)
        }
        val unmatchedStop = buildBoard {
            row(FixedHorizontalTrack, HorizontalStop(2), EndingTrack)
            row(Empty, UpPlatform(2, isFull = true), Empty)
        }
        val level = Level("Passenger pickup", matchingStop, RED, cars, tracks = 0)

        val missingPassenger = level.copy(board = unmatchedStop)
        assertEquals(setOf(matchingStop), solver.findSolutions(level))
        assertTrue(solver.findSolutions(missingPassenger).isEmpty())
        assertEquals(matchingStop, solver.findFirstSolution(level))
        assertNull(solver.findFirstSolution(missingPassenger))
    }
}
