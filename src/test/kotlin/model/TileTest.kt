package model

import model.Action.TakePassenger
import model.Board.Companion.buildBoard
import model.Board.Companion.row
import model.Direction.DOWN
import model.Direction.LEFT
import model.Direction.RIGHT
import model.Direction.UP
import model.Tile.BaseHorizontalTrack.FixedHorizontalTrack
import model.Tile.BaseHorizontalTrack.HorizontalStop
import model.Tile.Empty
import model.Tile.Fork.BaseUpLeftRightFork.UpLeftRightFork
import model.Tile.LeftTunnel
import model.Tile.Platform.UpPlatform
import model.Tile.Turn.BaseDownRightTurn.DownRightTurn
import model.TunnelColor.GRAY
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class TileTest {
    @ParameterizedTest
    @CsvSource("UP, 2, 3, RIGHT", "LEFT, 3, 2, DOWN")
    fun turnsRouteCarsFromEitherEntrance(
        direction: Direction,
        row: Int,
        column: Int,
        exitDirection: Direction,
    ) {
        val car = Car(1, CarPosition(2, 2, direction))

        assertEquals(CarPosition(row, column, exitDirection), DownRightTurn.getNextPosition(car, emptyMap(), null))
    }

    @ParameterizedTest
    @CsvSource("DOWN, 2, 1, LEFT", "RIGHT, 1, 2, UP", "LEFT, 2, 1, LEFT")
    fun forksRouteEachEntrance(
        direction: Direction,
        row: Int,
        column: Int,
        exitDirection: Direction,
    ) {
        val car = Car(1, CarPosition(2, 2, direction))

        assertEquals(CarPosition(row, column, exitDirection), UpLeftRightFork.getNextPosition(car, emptyMap(), null))
    }

    @Test
    fun rejectsMovementThroughAnUnconnectedSide() {
        val car = Car(1, CarPosition(2, 2, DOWN))

        assertThrows(IllegalStateException::class.java) {
            DownRightTurn.getNextPosition(car, emptyMap(), null)
        }
    }

    @Test
    fun enteringATunnelMovesTheCarOneTilePastThePairedExit() {
        val tunnel = LeftTunnel(GRAY)
        val entrance = CarPosition(0, 1, RIGHT)
        val exits = mapOf(entrance to CarPosition(3, 3, UP))

        assertEquals(CarPosition(2, 3, UP), tunnel.getNextPosition(Car(1, entrance), exits, null))
        assertEquals(
            CarPosition(0, 0, LEFT),
            tunnel.getNextPosition(Car(1, entrance.copy(direction = LEFT)), exits, null),
        )
    }

    @Test
    fun stopBoardsOnlyTheMatchingCarAndHoldsItWhileBoarding() {
        val stop = HorizontalStop(1)
        val board = buildBoard {
            row(FixedHorizontalTrack, stop, FixedHorizontalTrack)
            row(Empty, UpPlatform(1, isFull = true), Empty)
        }
        val car = Car(1, CarPosition(0, 1, RIGHT))
        val pickup = TakePassenger(1, Position(1, 1))

        assertEquals(pickup, stop.getAction(board, car))
        assertNull(stop.getAction(board, car.copy(number = 2)))
        assertNull(stop.getAction(board.withAppliedActions(listOf(pickup)), car))
        assertEquals(car.position, stop.getNextPosition(car, emptyMap(), 0))
        assertEquals(car.position, stop.getNextPosition(car, emptyMap(), 1))
        assertEquals(CarPosition(0, 2, RIGHT), stop.getNextPosition(car, emptyMap(), null))
    }
}
