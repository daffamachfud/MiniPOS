package id.daffamachfud.minipos.core.domain.cart

import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.CartItem
import id.daffamachfud.minipos.core.model.Product

object CartEditor {
    fun add(cart: Cart, product: Product, quantity: Int = 1): Cart {
        require(quantity >= 1) { "Add quantity must be at least 1" }

        val existing = cart.items.find { it.productId == product.id }
        val updatedItems = if (existing == null) {
            cart.items + CartItem(
                productId = product.id,
                name = product.name,
                unitPrice = product.price,
                quantity = quantity,
            )
        } else {
            cart.items.map { item ->
                if (item.productId == product.id) {
                    item.copy(quantity = item.quantity + quantity)
                } else {
                    item
                }
            }
        }
        return cart.copy(items = updatedItems)
    }

    fun decrease(cart: Cart, productId: String, quantity: Int = 1): Cart {
        require(quantity >= 1) { "Decrease quantity must be at least 1" }
        val existing = cart.items.find { it.productId == productId }
        require(existing != null) { "Product $productId is not in the cart" }

        val remaining = existing.quantity - quantity
        require(remaining >= 0) { "Decrease would make quantity negative" }

        val updatedItems = if (remaining == 0) {
            cart.items.filter { it.productId != productId }
        } else {
            cart.items.map { item ->
                if (item.productId == productId) {
                    item.copy(quantity = remaining)
                } else {
                    item
                }
            }
        }
        return cart.copy(items = updatedItems)
    }

    fun remove(cart: Cart, productId: String): Cart {
        require(cart.items.any { it.productId == productId }) {
            "Product $productId is not in the cart"
        }
        return cart.copy(items = cart.items.filter { it.productId != productId })
    }

    fun edit(cart: Cart, productId: String, quantity: Int): Cart {
        require(quantity >= 0) { "Edit quantity must not be negative" }
        require(cart.items.any { it.productId == productId }) {
            "Product $productId is not in the cart"
        }

        val updatedItems = if (quantity == 0) {
            cart.items.filter { it.productId != productId }
        } else {
            cart.items.map { item ->
                if (item.productId == productId) {
                    item.copy(quantity = quantity)
                } else {
                    item
                }
            }
        }
        return cart.copy(items = updatedItems)
    }
}
