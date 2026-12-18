package id.daffamachfud.minipos.core.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ProductCartBillTest {
    @Test
    fun product_keepsPriceAsMoney() {
        val product = Product(
            id = "p1",
            name = "Kopi",
            price = Money(15_000),
            stock = 10,
        )

        assertEquals(Money(15_000), product.price)
        assertEquals(10, product.stock)
    }

    @Test(expected = IllegalArgumentException::class)
    fun product_rejectsBlankId() {
        Product(
            id = " ",
            name = "Kopi",
            price = Money(15_000),
            stock = 10,
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun product_rejectsNegativeStock() {
        Product(
            id = "p1",
            name = "Kopi",
            price = Money(15_000),
            stock = -1,
        )
    }

    @Test
    fun cartItem_snapshotsNameAndUnitPrice() {
        val item = CartItem(
            productId = "p1",
            name = "Kopi",
            unitPrice = Money(15_000),
            quantity = 2,
        )

        assertEquals("p1", item.productId)
        assertEquals("Kopi", item.name)
        assertEquals(Money(15_000), item.unitPrice)
        assertEquals(2, item.quantity)
    }

    @Test(expected = IllegalArgumentException::class)
    fun cartItem_rejectsQuantityZero() {
        CartItem(
            productId = "p1",
            name = "Kopi",
            unitPrice = Money(15_000),
            quantity = 0,
        )
    }

    @Test
    fun cart_canStartEmpty() {
        val cart = Cart()

        assertTrue(cart.items.isEmpty())
    }

    @Test(expected = IllegalArgumentException::class)
    fun cartItem_rejectsBlankProductId () {
        CartItem(
            productId = "",
            name = "Kopi",
            unitPrice = Money(15_000),
            quantity = 1,
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun cartItem_rejectsBlankName () {
        CartItem(
            productId = "12",
            name = "",
            unitPrice = Money(15_000),
            quantity = 1,
        )
    }

    @Test
    fun bill_holdsCalculatedMoneyFields() {
        val bill = Bill(
            subtotal = Money(30_000),
            discount = Money(0),
            tax = Money(3_000),
            rounding = Money(0),
            grandTotal = Money(33_000),
        )

        assertEquals(Money(30_000), bill.subtotal)
        assertEquals(Money(3_000), bill.tax)
        assertEquals(Money(33_000), bill.grandTotal)
    }

    @Test(expected = IllegalArgumentException::class)
    fun product_rejectsNegativePrice() {
        Product(
            id = "p1",
            name = "Kopi",
            price = Money(-15_000),
            stock = 10,
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun cartItem_rejectsNegativePrice () {
        CartItem(
            productId = "12",
            name = "Kopi",
            unitPrice = Money(-15_000),
            quantity = 1,
        )
    }
}
