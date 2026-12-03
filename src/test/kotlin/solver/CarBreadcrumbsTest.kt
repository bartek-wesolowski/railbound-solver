package solver

import model.Car
import model.CarPosition
import model.Cars
import model.Direction.DOWN
import model.Direction.LEFT
import model.Direction.RIGHT
import model.Direction.UP
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class CarBreadcrumbsTest {
    @Test
    fun recordsStartingPositionsByCarNumber() {
        val firstStart = CarPosition(0, 0, RIGHT)
        val secondStart = CarPosition(1, 0, UP)
        val history = CarBreadcrumbs(Cars(Car(2, secondStart), Car(1, firstStart)), rows = 2, columns = 3)

        assertTrue(history.contains(1, firstStart))
        assertTrue(history.contains(2, secondStart))
        assertFalse(history.contains(1, secondStart))
        assertFalse(history.contains(2, firstStart))
    }

    @Test
    fun tracksDirectionsIndependentlyAtTheSamePosition() {
        val facingRight = CarPosition(0, 1, RIGHT)
        val facingLeft = facingRight.copy(direction = LEFT)
        val start = CarBreadcrumbs(Cars(Car(1, facingRight)), rows = 2, columns = 3)

        assertFalse(start.contains(1, facingLeft))

        val history = start.plus(1, facingLeft)

        assertTrue(history.contains(1, facingRight))
        assertTrue(history.contains(1, facingLeft))
        assertFalse(history.contains(1, facingRight.copy(direction = UP)))
    }

    @Test
    fun recordsPositionsAcrossBitsetWordBoundaries() {
        val start = CarPosition(0, 0, DOWN)
        val lastPositionInFirstWord = CarPosition(1, 7, RIGHT)
        val firstPositionInSecondWord = CarPosition(2, 0, UP)
        val lastPositionOnBoard = CarPosition(2, 7, RIGHT)
        val history = CarBreadcrumbs(Cars(Car(1, start)), rows = 3, columns = 8)
            .plus(1, lastPositionInFirstWord)
            .plus(1, firstPositionInSecondWord)
            .plus(1, lastPositionOnBoard)

        assertTrue(history.contains(1, start))
        assertTrue(history.contains(1, lastPositionInFirstWord))
        assertTrue(history.contains(1, firstPositionInSecondWord))
        assertTrue(history.contains(1, lastPositionOnBoard))
        assertFalse(history.contains(1, start.copy(direction = UP)))
        assertFalse(history.contains(1, firstPositionInSecondWord.copy(direction = DOWN)))
    }

    @Test
    fun keepsParentAndSiblingHistoriesIndependent() {
        val start = CarPosition(0, 0, RIGHT)
        val firstMove = CarPosition(0, 1, RIGHT)
        val secondMove = CarPosition(1, 0, DOWN)
        val parent = CarBreadcrumbs(Cars(Car(1, start)), rows = 2, columns = 3)
        val firstBranch = parent.plus(1, firstMove)
        val secondBranch = parent.plus(1, secondMove)

        assertFalse(parent.contains(1, firstMove))
        assertFalse(parent.contains(1, secondMove))
        assertTrue(firstBranch.contains(1, firstMove))
        assertFalse(firstBranch.contains(1, secondMove))
        assertTrue(secondBranch.contains(1, secondMove))
        assertFalse(secondBranch.contains(1, firstMove))
    }

    @Test
    fun resetsOnlyTheSelectedCarAndAllowsNewVisits() {
        val firstStart = CarPosition(0, 0, RIGHT)
        val secondStart = CarPosition(1, 0, UP)
        val nextPosition = CarPosition(0, 1, RIGHT)
        val history = CarBreadcrumbs(Cars(Car(1, firstStart), Car(2, secondStart)), rows = 2, columns = 3)
            .plus(1, nextPosition)
        val reset = history.reset(1)

        assertFalse(reset.contains(1, firstStart))
        assertFalse(reset.contains(1, nextPosition))
        assertTrue(reset.contains(2, secondStart))
        assertTrue(history.contains(1, firstStart))
        assertTrue(history.contains(1, nextPosition))

        val newHistory = reset.plus(1, nextPosition)

        assertTrue(newHistory.contains(1, nextPosition))
        assertFalse(newHistory.contains(1, firstStart))
        assertTrue(newHistory.contains(2, secondStart))
        assertFalse(reset.contains(1, nextPosition))
    }
}
