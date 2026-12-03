package solver

import model.Action.TakePassenger
import model.Action.ToggleColor
import model.Car
import model.CarPosition
import model.Cars
import model.Color.PINK
import model.Direction.RIGHT
import model.Position
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class GetInProgressTest {
    private val firstPickup = TakePassenger(1, Position(1, 0))
    private val secondPickup = TakePassenger(2, Position(1, 1))
    private val initial = GetInProgress(Cars(Car(1, CarPosition(0, 0, RIGHT)), Car(2, CarPosition(0, 1, RIGHT))))

    @Test
    fun advancesAndClearsBoardingIndependentlyForEachCar() {
        val firstBoarding = initial.update(listOf(firstPickup))
        val bothBoarding = firstBoarding.update(listOf(secondPickup))
        val secondBoarding = bothBoarding.update(emptyList())
        val complete = secondBoarding.update(emptyList())

        assertNull(initial[1])
        assertEquals(0, firstBoarding[1])
        assertNull(firstBoarding[2])
        assertEquals(1, bothBoarding[1])
        assertEquals(0, bothBoarding[2])
        assertNull(secondBoarding[1])
        assertEquals(1, secondBoarding[2])
        assertNull(complete[1])
        assertNull(complete[2])
        assertEquals(initial, complete)
        assertEquals(initial.hashCode(), complete.hashCode())
    }

    @Test
    fun aSwitchActionDoesNotStartBoarding() {
        assertEquals(initial, initial.update(listOf(ToggleColor(PINK))))
    }
}
