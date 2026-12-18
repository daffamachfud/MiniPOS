package id.daffamachfud.minipos.core.domain.cart

import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.CartItem
import id.daffamachfud.minipos.core.model.Money
import id.daffamachfud.minipos.core.model.Product
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CartEditorTest {
    @Test
    fun add_toEmptyCart_createsOneItemFromProductSnapshot() {
        val cart = CartEditor.add(Cart(), product(id = "p1", name = "Kopi", amount = 15_000))

        assertEquals(1, cart.items.size)
        val item = cart.items.first()
        assertEquals("p1", item.productId)
        assertEquals("Kopi", item.name)
        assertEquals(Money(15_000), item.unitPrice)
        assertEquals(1, item.quantity)
    }

    @Test
    fun add_sameProductTwice_mergesQuantity() {
        val kopi = product(id = "p1", name = "Kopi", amount = 15_000)
        val afterFirst = CartEditor.add(Cart(), kopi)
        val afterSecond = CartEditor.add(afterFirst, kopi, quantity = 2)

        assertEquals(1, afterSecond.items.size)
        assertEquals(3, afterSecond.items.first().quantity)
    }

    @Test
    fun add_differentProducts_keepsTwoLines() {
        val cart = CartEditor.add(
            CartEditor.add(Cart(), product(id = "p1", name = "Kopi", amount = 15_000)),
            product(id = "p2", name = "Teh", amount = 10_000),
        )

        assertEquals(2, cart.items.size)
        assertEquals("p1", cart.items[0].productId)
        assertEquals("p2", cart.items[1].productId)
    }

    @Test
    fun add_sameProduct_keepsOriginalSnapshotPrice() {
        val afterFirst = CartEditor.add(
            Cart(),
            product(id = "p1", name = "Kopi", amount = 15_000),
        )
        val afterSecond = CartEditor.add(
            afterFirst,
            product(id = "p1", name = "Kopi Baru", amount = 18_000),
        )

        val item = afterSecond.items.single()
        assertEquals("Kopi", item.name)
        assertEquals(Money(15_000), item.unitPrice)
        assertEquals(2, item.quantity)
    }

    @Test(expected = IllegalArgumentException::class)
    fun add_rejectsQuantityLessThanOne() {
        CartEditor.add(
            Cart(),
            product(id = "p1", name = "Kopi", amount = 15_000),
            quantity = 0,
        )
    }

    @Test
    fun decrease_reducesQuantity() {
        val cart = cartWith(item(productId = "p1", quantity = 3))

        val updated = CartEditor.decrease(cart, productId = "p1")

        assertEquals(2, updated.items.single().quantity)
    }

    @Test
    fun decrease_toZero_removesItem() {
        val cart = cartWith(item(productId = "p1", quantity = 1))

        val updated = CartEditor.decrease(cart, productId = "p1")

        assertTrue(updated.items.isEmpty())
    }

    @Test(expected = IllegalArgumentException::class)
    fun decrease_rejectsQuantityLessThanOne() {
        val cart = cartWith(item(productId = "p1", quantity = 2))

        CartEditor.decrease(cart, productId = "p1", quantity = 0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun decrease_missingProduct_isRejected() {
        CartEditor.decrease(Cart(), productId = "p1")
    }

    @Test(expected = IllegalArgumentException::class)
    fun decrease_missingProduct_inNonEmptyCart_isRejected() {
        val cart = cartWith(item(productId = "p1", quantity = 1))

        CartEditor.decrease(cart, productId = "p2")
    }

    @Test
    fun add_sameProduct_keepsOtherItemsUnchanged() {
        val cart = cartWith(
            item(productId = "p1", quantity = 1),
            item(productId = "p2", name = "Teh", amount = 10_000, quantity = 1),
        )

        val updated = CartEditor.add(
            cart,
            product(id = "p1", name = "Kopi", amount = 15_000),
            quantity = 2,
        )

        assertEquals(2, updated.items.size)
        assertEquals(3, updated.items[0].quantity)
        assertEquals("p2", updated.items[1].productId)
        assertEquals(1, updated.items[1].quantity)
    }

    @Test
    fun decrease_keepsOtherItemsUnchanged() {
        val cart = cartWith(
            item(productId = "p1", quantity = 3),
            item(productId = "p2", name = "Teh", amount = 10_000, quantity = 1),
        )

        val updated = CartEditor.decrease(cart, productId = "p1")

        assertEquals(2, updated.items.size)
        assertEquals(2, updated.items[0].quantity)
        assertEquals("p2", updated.items[1].productId)
        assertEquals(1, updated.items[1].quantity)
    }

    @Test(expected = IllegalArgumentException::class)
    fun decrease_moreThanCurrentQuantity_isRejected() {
        val cart = cartWith(item(productId = "p1", quantity = 1))

        CartEditor.decrease(cart, productId = "p1", quantity = 2)
    }

    @Test
    fun remove_deletesItem() {
        val cart = cartWith(
            item(productId = "p1", quantity = 2),
            item(productId = "p2", name = "Teh", amount = 10_000, quantity = 1),
        )

        val updated = CartEditor.remove(cart, productId = "p1")

        assertEquals(1, updated.items.size)
        assertEquals("p2", updated.items.single().productId)
    }

    @Test(expected = IllegalArgumentException::class)
    fun remove_missingProduct_isRejected() {
        CartEditor.remove(Cart(), productId = "p1")
    }

    @Test
    fun edit_selectedProduct_updatesQuantity() {
        val cart = cartWith(
            item(productId = "p1", quantity = 2),
            item(productId = "p2", name = "Teh", amount = 10_000, quantity = 1),
        )

        val updated = CartEditor.edit(cart, productId = "p1", quantity = 5)

        assertEquals(2, updated.items.size)
        assertEquals(5, updated.items[0].quantity)
        assertEquals(1, updated.items[1].quantity)
        assertEquals("Kopi", updated.items[0].name)
        assertEquals(Money(15_000), updated.items[0].unitPrice)
    }

    @Test
    fun edit_toZero_removesSelectedProduct() {
        val cart = cartWith(
            item(productId = "p1", quantity = 2),
            item(productId = "p2", name = "Teh", amount = 10_000, quantity = 1),
        )

        val updated = CartEditor.edit(cart, productId = "p1", quantity = 0)

        assertEquals(1, updated.items.size)
        assertEquals("p2", updated.items.single().productId)
    }

    @Test(expected = IllegalArgumentException::class)
    fun edit_missingProduct_isRejected() {
        CartEditor.edit(Cart(), productId = "p1", quantity = 2)
    }

    @Test(expected = IllegalArgumentException::class)
    fun edit_negativeQuantity_isRejected() {
        val cart = cartWith(item(productId = "p1", quantity = 2))

        CartEditor.edit(cart, productId = "p1", quantity = -1)
    }

    @Test
    fun edit_doesNotMutateOriginalCart() {
        val original = cartWith(item(productId = "p1", quantity = 2))

        val updated = CartEditor.edit(original, productId = "p1", quantity = 4)

        assertEquals(2, original.items.single().quantity)
        assertEquals(4, updated.items.single().quantity)
    }

    @Test
    fun operations_doNotMutateOriginalCart() {
        val original = Cart()
        val afterAdd = CartEditor.add(
            original,
            product(id = "p1", name = "Kopi", amount = 15_000),
        )
        val afterDecrease = CartEditor.decrease(afterAdd, productId = "p1")

        assertTrue(original.items.isEmpty())
        assertEquals(1, afterAdd.items.single().quantity)
        assertTrue(afterDecrease.items.isEmpty())
    }

    private fun product(
        id: String,
        name: String,
        amount: Long,
    ): Product {
        return Product(
            id = id,
            name = name,
            price = Money(amount),
            stock = 10,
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
