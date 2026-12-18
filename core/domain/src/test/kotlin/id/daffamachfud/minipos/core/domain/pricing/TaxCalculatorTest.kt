package id.daffamachfud.minipos.core.domain.pricing

import id.daffamachfud.minipos.core.model.Money
import org.junit.Assert.assertEquals
import org.junit.Test

class TaxCalculatorTest {
    @Test
    fun zeroPercent_returnsZero() {
        val tax = TaxCalculator.calculate(
            taxableBase = Money(30_000),
            percent = 0,
        )

        assertEquals(Money(0), tax)
    }

    @Test
    fun elevenPercent_appliesToTaxableBase() {
        val tax = TaxCalculator.calculate(
            taxableBase = Money(100_000),
            percent = 11,
        )

        assertEquals(Money(11_000), tax)
    }

    @Test
    fun usesIntegerDivision() {
        val tax = TaxCalculator.calculate(
            taxableBase = Money(10_001),
            percent = 11,
        )

        assertEquals(Money(1_100), tax)
    }

    @Test
    fun appliesToBaseAfterDiscount() {
        val subtotal = Money(100_000)
        val discount = DiscountCalculator.calculate(
            subtotal = subtotal,
            percent = 10,
            nominal = Money(0),
        )
        val taxableBase = subtotal - discount

        val tax = TaxCalculator.calculate(
            taxableBase = taxableBase,
            percent = 11,
        )

        assertEquals(Money(9_900), tax)
    }

    @Test
    fun zeroTaxableBase_returnsZero() {
        val tax = TaxCalculator.calculate(
            taxableBase = Money(0),
            percent = 11,
        )

        assertEquals(Money(0), tax)
    }

    @Test
    fun keepsCurrencyFromTaxableBase() {
        val tax = TaxCalculator.calculate(
            taxableBase = Money(50_000),
            percent = 11,
        )

        assertEquals(Money(5_500), tax)
    }

    @Test(expected = IllegalArgumentException::class)
    fun percentOver100_isRejected() {
        TaxCalculator.calculate(
            taxableBase = Money(10_000),
            percent = 101,
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun negativePercent_isRejected() {
        TaxCalculator.calculate(
            taxableBase = Money(10_000),
            percent = -1,
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun negativeTaxableBase_isRejected() {
        TaxCalculator.calculate(
            taxableBase = Money(-1),
            percent = 11,
        )
    }
}
