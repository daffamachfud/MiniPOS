package id.daffamachfud.minipos.core.domain.cart

import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.CartItem
import id.daffamachfud.minipos.core.model.Currency
import id.daffamachfud.minipos.core.model.Money
import org.junit.Assert.assertEquals
import org.junit.Test

class CartCalculatorTest {
    @Test
    fun lineTotal_isUnitPriceTimesQuantity() {
        val item = cartItem(amount = 15_000, quantity = 2)

        val total = CartCalculator.lineTotal(item)

        assertEquals(Money(30_000), total)
    }

    @Test
    fun lineTotal_forQuantityOne_equalsUnitPrice() {
        val item = cartItem(amount = 12_500, quantity = 1)

        val total = CartCalculator.lineTotal(item)

        assertEquals(Money(12_500), total)
    }

    @Test
    fun lineTotal_forZeroPrice_isZero() {
        val item = cartItem(amount = 0, quantity = 3)

        val total = CartCalculator.lineTotal(item)

        assertEquals(Money(0), total)
    }

    @Test
    fun subtotal_emptyCart_isZero() {
        val total = CartCalculator.subtotal(Cart())

        assertEquals(Money(0), total)
    }

    @Test
    fun subtotal_oneItem_equalsLineTotal() {
        val cart = Cart(items = listOf(cartItem(amount = 15_000, quantity = 2)))

        val total = CartCalculator.subtotal(cart)

        assertEquals(Money(30_000), total)
    }

    @Test
    fun subtotal_multipleItems_sumsLineTotals() {
        val cart = Cart(
            items = listOf(
                cartItem(productId = "p1", amount = 15_000, quantity = 2),
                cartItem(productId = "p2", name = "Teh", amount = 10_000, quantity = 1),
            ),
        )

        val total = CartCalculator.subtotal(cart)

        assertEquals(Money(40_000), total)
    }

    @Test
    fun subtotal_usesSnapshotUnitPrice() {
        val cart = Cart(
            items = listOf(
                cartItem(productId = "p1", amount = 15_000, quantity = 2),
            ),
        )

        val total = CartCalculator.subtotal(cart)

        assertEquals(Money(30_000), total)
    }

    @Test(expected = IllegalArgumentException::class)
    fun subtotal_mixedCurrency_isRejected() {
        val cart = Cart(
            items = listOf(
                cartItem(productId = "p1", amount = 15_000, quantity = 1),
                cartItem(
                    productId = "p2",
                    name = "Tea",
                    amount = 10_000,
                    quantity = 1,
                    currency = Currency.USD,
                ),
            ),
        )

        CartCalculator.subtotal(cart)
    }

    private fun cartItem(
        productId: String = "p1",
        name: String = "Kopi",
        amount: Long,
        quantity: Int,
        currency: Currency = Currency.IDR,
    ): CartItem {
        return CartItem(
            productId = productId,
            name = name,
            unitPrice = Money(amount, currency),
            quantity = quantity,
        )
    }
}
