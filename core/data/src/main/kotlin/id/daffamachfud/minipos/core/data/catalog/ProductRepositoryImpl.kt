package id.daffamachfud.minipos.core.data.catalog

import id.daffamachfud.minipos.core.database.ProductDao
import id.daffamachfud.minipos.core.domain.catalog.ProductRepository
import id.daffamachfud.minipos.core.domain.stock.StockGuard
import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.Product

class ProductRepositoryImpl(
    private val productDao: ProductDao,
) : ProductRepository {
    override suspend fun getProducts(): List<Product> {
        return productDao.getAll().map(ProductMapper::toDomain)
    }

    override suspend fun getProduct(id: String): Product? {
        return productDao.getById(id)?.let(ProductMapper::toDomain)
    }

    override suspend fun seedIfEmpty() {
        if (productDao.getAll().isNotEmpty()) return

        productDao.upsertAll(
            ProductSeedData.products.map(ProductMapper::toEntity),
        )
    }

    override suspend fun decreaseStockForCart(cart: Cart) {
        val productsById = cart.items.associate { item ->
            val product = getProduct(item.productId)
                ?: throw IllegalArgumentException("Product not found: ${item.productId}")
            item.productId to product
        }

        StockGuard.ensureSufficientStock(cart, productsById)

        for (item in cart.items) {
            val updatedRows = productDao.decreaseStock(
                productId = item.productId,
                quantity = item.quantity,
            )
            require(updatedRows == 1) {
                "Failed to decrease stock for ${item.productId}"
            }
        }
    }
}
