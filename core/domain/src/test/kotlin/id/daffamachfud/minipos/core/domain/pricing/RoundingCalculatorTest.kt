package id.daffamachfud.minipos.core.domain.pricing

import id.daffamachfud.minipos.core.model.Money
import id.daffamachfud.minipos.core.model.RoundingConfig
import id.daffamachfud.minipos.core.model.RoundingMode
import org.junit.Assert.assertEquals
import org.junit.Test

class RoundingCalculatorTest {
    @Test
    fun none_returnsZeroAdjustment() {
        val adjustment = RoundingCalculator.calculate(
            amount = Money(111_450),
            config = RoundingConfig(mode = RoundingMode.NONE, unit = 1_000),
        )

        assertEquals(Money(0), adjustment)
    }

    @Test
    fun up_roundsToNextMultiple() {
        val adjustment = RoundingCalculator.calculate(
            amount = Money(111_450),
            config = RoundingConfig(mode = RoundingMode.UP, unit = 1_000),
        )

        assertEquals(Money(550), adjustment)
    }

    @Test
    fun up_exactMultiple_returnsZero() {
        val adjustment = RoundingCalculator.calculate(
            amount = Money(112_000),
            config = RoundingConfig(mode = RoundingMode.UP, unit = 1_000),
        )

        assertEquals(Money(0), adjustment)
    }

    @Test
    fun down_roundsToPreviousMultiple() {
        val adjustment = RoundingCalculator.calculate(
            amount = Money(111_450),
            config = RoundingConfig(mode = RoundingMode.DOWN, unit = 1_000),
        )

        assertEquals(Money(-450), adjustment)
    }

    @Test
    fun down_exactMultiple_returnsZero() {
        val adjustment = RoundingCalculator.calculate(
            amount = Money(111_000),
            config = RoundingConfig(mode = RoundingMode.DOWN, unit = 1_000),
        )

        assertEquals(Money(0), adjustment)
    }

    @Test
    fun nearest_exactMultiple_returnsZero() {
        val adjustment = RoundingCalculator.calculate(
            amount = Money(112_000),
            config = RoundingConfig(mode = RoundingMode.NEAREST, unit = 1_000),
        )

        assertEquals(Money(0), adjustment)
    }

    @Test
    fun nearest_roundsToClosestMultiple() {
        val adjustment = RoundingCalculator.calculate(
            amount = Money(111_400),
            config = RoundingConfig(mode = RoundingMode.NEAREST, unit = 1_000),
        )

        assertEquals(Money(-400), adjustment)
    }

    @Test
    fun nearest_midpoint_roundsAwayFromZeroLikeMround() {
        val adjustment = RoundingCalculator.calculate(
            amount = Money(111_500),
            config = RoundingConfig(mode = RoundingMode.NEAREST, unit = 1_000),
        )

        assertEquals(Money(500), adjustment)
    }

    @Test
    fun nearest_withUnit100_midpoint() {
        val adjustment = RoundingCalculator.calculate(
            amount = Money(111_450),
            config = RoundingConfig(mode = RoundingMode.NEAREST, unit = 100),
        )

        assertEquals(Money(50), adjustment)
    }

    @Test
    fun keepsCurrencyFromAmount() {
        val adjustment = RoundingCalculator.calculate(
            amount = Money(1_450),
            config = RoundingConfig(mode = RoundingMode.UP, unit = 100),
        )

        assertEquals(Money(50), adjustment)
    }
}
