package id.daffamachfud.minipos.core.domain.pricing

import id.daffamachfud.minipos.core.model.Bill
import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.CartItem
import id.daffamachfud.minipos.core.model.Money
import id.daffamachfud.minipos.core.model.RoundingConfig
import id.daffamachfud.minipos.core.model.RoundingMode
import org.junit.Assert.assertEquals
import org.junit.Test

class BillCalculatorTest {
    @Test
    fun emptyCart_returnsZeroBill() {
        val bill = BillCalculator.calculate(cart = Cart())

        assertEquals(
            Bill(
                subtotal = Money(0),
                discount = Money(0),
                tax = Money(0),
                rounding = Money(0),
                grandTotal = Money(0),
            ),
            bill,
        )
    }

    @Test
    fun noDiscountNoTax_grandTotalEqualsSubtotal() {
        val cart = Cart(
            items = listOf(
                cartItem(productId = "p1", amount = 15_000, quantity = 2),
            ),
        )

        val bill = BillCalculator.calculate(
            cart = cart,
            taxPercent = 0,
            roundingConfig = RoundingConfig(mode = RoundingMode.NONE),
        )

        assertEquals(Money(30_000), bill.subtotal)
        assertEquals(Money(0), bill.discount)
        assertEquals(Money(0), bill.tax)
        assertEquals(Money(0), bill.rounding)
        assertEquals(Money(30_000), bill.grandTotal)
    }

    @Test
    fun appliesDiscountThenTaxThenRounding() {
        val cart = Cart(
            items = listOf(
                cartItem(productId = "p1", amount = 100_000, quantity = 1),
            ),
        )

        val bill = BillCalculator.calculate(
            cart = cart,
            discountPercent = 10,
            discountNominal = Money(0),
            taxPercent = 11,
            roundingConfig = RoundingConfig(mode = RoundingMode.UP, unit = 1_000),
        )

        assertEquals(Money(100_000), bill.subtotal)
        assertEquals(Money(10_000), bill.discount)
        assertEquals(Money(9_900), bill.tax)
        assertEquals(Money(100), bill.rounding)
        assertEquals(Money(100_000), bill.grandTotal)
    }

    @Test
    fun percentThenNominalDiscount_isAppliedBeforeTax() {
        val cart = Cart(
            items = listOf(
                cartItem(productId = "p1", amount = 100_000, quantity = 1),
            ),
        )

        val bill = BillCalculator.calculate(
            cart = cart,
            discountPercent = 10,
            discountNominal = Money(5_000),
            taxPercent = 11,
            roundingConfig = RoundingConfig(mode = RoundingMode.NONE),
        )

        assertEquals(Money(100_000), bill.subtotal)
        assertEquals(Money(15_000), bill.discount)
        assertEquals(Money(9_350), bill.tax)
        assertEquals(Money(0), bill.rounding)
        assertEquals(Money(94_350), bill.grandTotal)
    }

    @Test
    fun multipleItems_usesCartSubtotal() {
        val cart = Cart(
            items = listOf(
                cartItem(productId = "p1", amount = 15_000, quantity = 2),
                cartItem(productId = "p2", name = "Teh", amount = 10_000, quantity = 1),
            ),
        )

        val bill = BillCalculator.calculate(
            cart = cart,
            taxPercent = 0,
            roundingConfig = RoundingConfig(mode = RoundingMode.NONE),
        )

        assertEquals(Money(40_000), bill.subtotal)
        assertEquals(Money(40_000), bill.grandTotal)
    }

    @Test
    fun downRounding_canMakeNegativeAdjustment() {
        val cart = Cart(
            items = listOf(
                cartItem(productId = "p1", amount = 111_450, quantity = 1),
            ),
        )

        val bill = BillCalculator.calculate(
            cart = cart,
            taxPercent = 0,
            roundingConfig = RoundingConfig(mode = RoundingMode.DOWN, unit = 1_000),
        )

        assertEquals(Money(111_450), bill.subtotal)
        assertEquals(Money(-450), bill.rounding)
        assertEquals(Money(111_000), bill.grandTotal)
    }

    private fun cartItem(
        productId: String,
        name: String = "Kopi",
        amount: Long,
        quantity: Int,
    ): CartItem {
        return CartItem(
            productId = productId,
            name = name,
            unitPrice = Money(amount),
            quantity = quantity,
        )
    }
}
