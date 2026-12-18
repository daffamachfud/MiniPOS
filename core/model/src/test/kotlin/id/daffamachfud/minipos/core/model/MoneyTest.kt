package id.daffamachfud.minipos.core.model

import org.junit.Assert.assertEquals
import org.junit.Test

class MoneyTest {
    @Test
    fun defaultCurrency_isIdr() {
        val money = Money(amount = 15_000)

        assertEquals(15_000L, money.amount)
        assertEquals(Currency.IDR, money.currency)
    }

    @Test
    fun plus_sameCurrency_addsAmount() {
        val total = Money(10_000) + Money(2_500)
        assertEquals(Money(12_500), total)
    }

    @Test
    fun minus_sameCurrency_subtractsAmount() {
        val total = Money(10_000) - Money(2_500)
        assertEquals(Money(7_500), total)
    }

    @Test
    fun times_quantity_multipliesAmount() {
        val total = Money(15_000) * 2
        assertEquals(Money(30_000), total)
    }

    @Test(expected = IllegalArgumentException::class)
    fun times_negativeQuantity_isRejected () {
        Money(10_000).times(-2)
    }

    @Test(expected = IllegalArgumentException::class)
    fun plus_differentCurrency_isRejected() {
        Money(10_000, Currency.IDR) + Money(10_000, Currency.USD)
    }
}
