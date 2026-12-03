package solver

import model.Board.Companion.buildBoard
import model.Board.Companion.row
import model.Car
import model.CarColor.RED
import model.CarPosition
import model.Cars
import model.Color.ORANGE
import model.Color.PINK
import model.Direction.DOWN
import model.Direction.LEFT
import model.Direction.RIGHT
import model.Level
import model.Tile.BaseHorizontalTrack.FixedHorizontalTrack
import model.Tile.BaseHorizontalTrack.HorizontalBarrier
import model.Tile.BaseHorizontalTrack.HorizontalToggle
import model.Tile.BaseHorizontalTrack.HorizontalTrack
import model.Tile.BaseVerticalTrack.FixedVerticalTrack
import model.Tile.Empty
import model.Tile.EndingTrack
import model.Tile.LeftTunnel
import model.Tile.Obstacle
import model.Tile.RightTunnel
import model.Tile.Turn.BaseDownLeftTurn.FixedDownLeftTurn
import model.Tile.Turn.BaseDownRightTurn.FixedDownRightTurn
import model.Tile.Turn.BaseUpLeftTurn.FixedUpLeftTurn
import model.Tile.Turn.BaseUpRightTurn.FixedUpRightTurn
import model.TunnelColor.GRAY
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class TrolleySolverTest {
    private val solver = Solver()

    @Test
    fun routesATrolleyToASwitchAndLeavesItAtADeadEnd() {
        val board = buildBoard {
            row(FixedHorizontalTrack, FixedHorizontalTrack, HorizontalBarrier(ORANGE, open = false), EndingTrack)
            row(FixedHorizontalTrack, Empty, HorizontalToggle(ORANGE), Obstacle)
        }
        val cars = Cars(Car(1, CarPosition(0, 0, RIGHT)), Car(0, CarPosition(1, 0, RIGHT), isTrolley = true))
        val level = Level("Trolley opens the gate", board, RED, cars, tracks = 1)

        val solutions = solver.findSolutions(level)
        val solution = solutions.single()
        assertEquals(HorizontalTrack, solution[1, 1])
        assertEquals(solution, solver.findFirstSolution(level))
        val completedRun = solver.getSolverStates(level).single { it.activeCars.all(Car::isTrolley) }
        assertEquals(CarPosition(1, 2, RIGHT), completedRun.activeCars.single().position)
        assertNull(solver.findFirstSolution(level.copy(tracks = 0)))
    }

    @Test
    fun allowsFurtherLapsToReopenAGateAndTerminatesIfItNeverOpens() {
        val gate = HorizontalBarrier(ORANGE, open = true)
        val straight = FixedHorizontalTrack
        val board = buildBoard {
            row(straight, straight, straight, straight, straight, straight, gate, EndingTrack)
            row(FixedDownRightTurn, straight, FixedDownLeftTurn, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle)
            row(FixedUpRightTurn, HorizontalToggle(ORANGE), FixedUpLeftTurn, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle)
        }
        val cars = Cars(Car(0, CarPosition(1, 1, RIGHT), isTrolley = true), Car(1, CarPosition(0, 0, RIGHT)))
        val level = Level("Loop reopens the gate", board, RED, cars, tracks = 0)
        val states = solver.getSolverStates(level).toList()
        assertEquals(gate.toggled(), states[6].board[0, 6])
        assertEquals(gate, states[9].board[0, 6])
        assertEquals(cars.first().position, states[6].activeCars.first().position)
        assertEquals(board, solver.findFirstSolution(level))

        val unreachable = buildBoard {
            row(straight, straight, straight, straight, straight, straight, HorizontalBarrier(PINK, open = false), EndingTrack)
            add(board.tiles[1])
            add(board.tiles[2])
        }
        assertNull(solver.findFirstSolution(level.copy(board = unreachable)))
    }

    @Test
    fun rejectsATrolleyReachingTheLocomotiveBeforeTheLastCar() {
        val board = buildBoard {
            row(FixedHorizontalTrack, FixedHorizontalTrack, Empty, EndingTrack)
        }
        val cars = Cars(Car(1, CarPosition(0, 0, RIGHT)), Car(0, CarPosition(0, 1, RIGHT), isTrolley = true))
        assertNull(solver.findFirstSolution(Level("Trolley reaches the locomotive", board, RED, cars, tracks = 1)))
    }

    @Test
    fun rejectsTrackPlacementsThatWouldUndoATrolleyStop() {
        val board = buildBoard {
            row(Obstacle, FixedVerticalTrack, Obstacle)
            row(FixedHorizontalTrack, Empty, Obstacle)
            row(Obstacle, Obstacle, EndingTrack)
        }
        val cars = Cars(Car(0, CarPosition(0, 1, DOWN), isTrolley = true), Car(1, CarPosition(1, 0, RIGHT)))
        val level = Level("Trolley and carriage converge on a gap", board, RED, cars, tracks = 1)

        assertEquals(cars, solver.getSolverStates(level).single().activeCars)
    }

    @Test
    fun rejectsAHeadOnSwapBetweenATrolleyAndANumberedCar() {
        val board = buildBoard {
            row(FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack)
        }
        val cars = Cars(Car(0, CarPosition(0, 1, LEFT), isTrolley = true), Car(1, CarPosition(0, 0, RIGHT)))
        val level = Level("Head-on swap", board, RED, cars, tracks = 0)
        assertEquals(cars, solver.getSolverStates(level).single().activeCars)
        assertNull(solver.findFirstSolution(level))
    }

    @Test
    fun sendsATrolleyThroughATunnelAndStopsAtTheExitWithoutTrack() {
        val straight = FixedHorizontalTrack
        val board = buildBoard {
            row(straight, straight, straight, straight, straight, EndingTrack)
            row(straight, LeftTunnel(GRAY), Obstacle, RightTunnel(GRAY), Obstacle, Obstacle)
        }
        val cars = Cars(Car(1, CarPosition(0, 0, RIGHT)), Car(99, CarPosition(1, 0, RIGHT), isTrolley = true))
        val level = Level("Tunnel dead end", board, RED, cars, tracks = 0)
        val completed = solver.getSolverStates(level).last()
        assertEquals(CarPosition(1, 3, RIGHT), completed.activeCars.single().position)
        assertEquals(board, solver.findFirstSolution(level))
    }

    @Test
    fun rejectsTwoTrolleysCrossingInTheSameTunnel() {
        val straight = FixedHorizontalTrack
        val board = buildBoard {
            row(straight, straight, straight, straight, EndingTrack)
            row(straight, LeftTunnel(GRAY), Obstacle, RightTunnel(GRAY), straight)
        }
        val cars = Cars(
            Car(-1, CarPosition(1, 0, RIGHT), isTrolley = true),
            Car(1, CarPosition(0, 0, RIGHT)),
            Car(-2, CarPosition(1, 4, LEFT), isTrolley = true),
        )
        val level = Level("Trolleys enter opposite tunnel mouths", board, RED, cars, tracks = 0)
        assertEquals(2, solver.getSolverStates(level).count())
        assertNull(solver.findFirstSolution(level))
    }
}
