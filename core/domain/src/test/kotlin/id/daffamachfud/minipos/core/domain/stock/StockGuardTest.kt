package id.daffamachfud.minipos.core.domain.stock

import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.CartItem
import id.daffamachfud.minipos.core.model.Money
import id.daffamachfud.minipos.core.model.Product
import org.junit.Test

class StockGuardTest {
    @Test
    fun emptyCart_isAccepted() {
        StockGuard.ensureSufficientStock(
            cart = Cart(),
            productsById = emptyMap(),
        )
    }

    @Test
    fun quantityWithinStock_isAccepted() {
        val cart = cartWith(item(productId = "p1", quantity = 2))
        val products = mapOf("p1" to product(id = "p1", stock = 5))

        StockGuard.ensureSufficientStock(cart, products)
    }

    @Test
    fun quantityEqualToStock_isAccepted() {
        val cart = cartWith(item(productId = "p1", quantity = 3))
        val products = mapOf("p1" to product(id = "p1", stock = 3))

        StockGuard.ensureSufficientStock(cart, products)
    }

    @Test(expected = IllegalArgumentException::class)
    fun quantityAboveStock_isRejected() {
        val cart = cartWith(item(productId = "p1", quantity = 4))
        val products = mapOf("p1" to product(id = "p1", stock = 3))

        StockGuard.ensureSufficientStock(cart, products)
    }

    @Test(expected = IllegalArgumentException::class)
    fun zeroStock_isRejected() {
        val cart = cartWith(item(productId = "p1", quantity = 1))
        val products = mapOf("p1" to product(id = "p1", stock = 0))

        StockGuard.ensureSufficientStock(cart, products)
    }

    @Test(expected = IllegalArgumentException::class)
    fun missingProduct_isRejected() {
        val cart = cartWith(item(productId = "p1", quantity = 1))

        StockGuard.ensureSufficientStock(cart, productsById = emptyMap())
    }

    @Test
    fun multipleItems_allWithinStock_isAccepted() {
        val cart = cartWith(
            item(productId = "p1", quantity = 2),
            item(productId = "p2", name = "Teh", amount = 10_000, quantity = 1),
        )
        val products = mapOf(
            "p1" to product(id = "p1", stock = 5),
            "p2" to product(id = "p2", name = "Teh", stock = 1),
        )

        StockGuard.ensureSufficientStock(cart, products)
    }

    @Test(expected = IllegalArgumentException::class)
    fun multipleItems_oneAboveStock_isRejected() {
        val cart = cartWith(
            item(productId = "p1", quantity = 2),
            item(productId = "p2", name = "Teh", amount = 10_000, quantity = 3),
        )
        val products = mapOf(
            "p1" to product(id = "p1", stock = 5),
            "p2" to product(id = "p2", name = "Teh", stock = 1),
        )

        StockGuard.ensureSufficientStock(cart, products)
    }

    private fun product(
        id: String,
        name: String = "Kopi",
        stock: Int,
    ): Product {
        return Product(
            id = id,
            name = name,
            price = Money(15_000),
            stock = stock,
        )
    }

    private fun item(
        productId: String,
        name: String = "Kopi",
        amount: Long = 15_000,
        quantity: Int,
    ): CartItem {
        return CartItem(
            productId = productId,
            name = name,
            unitPrice = Money(amount),
            quantity = quantity,
        )
    }

    private fun cartWith(vararg items: CartItem): Cart {
        return Cart(items = items.toList())
    }
}
