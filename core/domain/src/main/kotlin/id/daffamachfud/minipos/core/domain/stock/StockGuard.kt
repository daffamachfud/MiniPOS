package id.daffamachfud.minipos.core.domain.stock

import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.Product

object StockGuard {
    fun ensureSufficientStock(
        cart: Cart,
        productsById: Map<String, Product>,
    ) {
        for (item in cart.items) {
            val product = productsById[item.productId]
                ?: throw IllegalArgumentException("Product not found: ${item.productId}")

            require(item.quantity <= product.stock) {
                "Insufficient stock for ${item.productId}: requested ${item.quantity}, available ${product.stock}"
            }
        }
    }
}
