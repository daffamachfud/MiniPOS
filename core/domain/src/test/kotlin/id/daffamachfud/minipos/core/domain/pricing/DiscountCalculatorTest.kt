package id.daffamachfud.minipos.core.domain.pricing

import id.daffamachfud.minipos.core.model.Currency
import id.daffamachfud.minipos.core.model.Money
import org.junit.Assert.assertEquals
import org.junit.Test

class DiscountCalculatorTest {
    @Test
    fun noDiscount_returnsZero() {
        val discount = DiscountCalculator.calculate(
            subtotal = Money(30_000),
            percent = 0,
            nominal = Money(0),
        )

        assertEquals(Money(0), discount)
    }

    @Test
    fun defaultPercentAndNominal_areZero() {
        val discount = DiscountCalculator.calculate(subtotal = Money(30_000))

        assertEquals(Money(0), discount)
    }

    @Test
    fun defaultNominal_isZeroWhenPercentProvided() {
        val discount = DiscountCalculator.calculate(
            subtotal = Money(30_000),
            percent = 10,
        )

        assertEquals(Money(3_000), discount)
    }

    @Test
    fun percentOnly_appliesToSubtotal() {
        val discount = DiscountCalculator.calculate(
            subtotal = Money(30_000),
            percent = 10,
            nominal = Money(0),
        )

        assertEquals(Money(3_000), discount)
    }

    @Test
    fun percentOnly_usesIntegerDivision() {
        val discount = DiscountCalculator.calculate(
            subtotal = Money(10_001),
            percent = 10,
            nominal = Money(0),
        )

        assertEquals(Money(1_000), discount)
    }

    @Test
    fun nominalOnly_returnsNominalAmount() {
        val discount = DiscountCalculator.calculate(
            subtotal = Money(30_000),
            percent = 0,
            nominal = Money(5_000),
        )

        assertEquals(Money(5_000), discount)
    }

    @Test
    fun percentThenNominal_appliesPercentFirst() {
        val discount = DiscountCalculator.calculate(
            subtotal = Money(100_000),
            percent = 10,
            nominal = Money(5_000),
        )

        assertEquals(Money(15_000), discount)
    }

    @Test
    fun nominalExceedingSubtotal_isCapped() {
        val discount = DiscountCalculator.calculate(
            subtotal = Money(10_000),
            percent = 0,
            nominal = Money(50_000),
        )

        assertEquals(Money(10_000), discount)
    }

    @Test
    fun percentAndNominalExceeding_isCappedAtSubtotal() {
        val discount = DiscountCalculator.calculate(
            subtotal = Money(10_000),
            percent = 50,
            nominal = Money(8_000),
        )

        assertEquals(Money(10_000), discount)
    }

    @Test
    fun fullPercent_equalsSubtotal() {
        val discount = DiscountCalculator.calculate(
            subtotal = Money(25_000),
            percent = 100,
            nominal = Money(0),
        )

        assertEquals(Money(25_000), discount)
    }

    @Test(expected = IllegalArgumentException::class)
    fun percentOver100_isRejected() {
        DiscountCalculator.calculate(
            subtotal = Money(10_000),
            percent = 101,
            nominal = Money(0),
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun negativePercent_isRejected() {
        DiscountCalculator.calculate(
            subtotal = Money(10_000),
            percent = -1,
            nominal = Money(0),
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun negativeNominal_isRejected() {
        DiscountCalculator.calculate(
            subtotal = Money(10_000),
            percent = 0,
            nominal = Money(-1),
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun mixedCurrencyNominal_isRejected() {
        DiscountCalculator.calculate(
            subtotal = Money(10_000, Currency.IDR),
            percent = 0,
            nominal = Money(1_000, Currency.USD),
        )
    }
}
