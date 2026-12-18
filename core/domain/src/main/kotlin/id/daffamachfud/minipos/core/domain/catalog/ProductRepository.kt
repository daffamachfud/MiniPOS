package id.daffamachfud.minipos.core.domain.catalog

import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>

    suspend fun getProduct(id: String): Product?

    suspend fun seedIfEmpty()

    suspend fun decreaseStockForCart(cart: Cart)
}
