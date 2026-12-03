package model

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class CarPositionTest {
    @ParameterizedTest
    @CsvSource("UP, -1, 0", "DOWN, 1, 0", "LEFT, 0, -1", "RIGHT, 0, 1")
    fun movesOneTileForwardWithoutChangingDirection(direction: Direction, rowOffset: Int, columnOffset: Int) {
        val position = CarPosition(2, 3, direction)

        assertEquals(CarPosition(2 + rowOffset, 3 + columnOffset, direction), position.moveForward())
    }

    @ParameterizedTest
    @CsvSource("UP, LEFT, RIGHT", "DOWN, RIGHT, LEFT", "LEFT, DOWN, UP", "RIGHT, UP, DOWN")
    fun turnsAdvanceOneTileInTheNewDirection(direction: Direction, left: Direction, right: Direction) {
        val position = CarPosition(2, 3, direction)

        assertEquals(position.copy(direction = left).moveForward(), position.turnLeft())
        assertEquals(position.copy(direction = right).moveForward(), position.turnRight())
    }
}
