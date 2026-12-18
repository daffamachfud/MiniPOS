package id.daffamachfud.minipos.core.data.catalog

import id.daffamachfud.minipos.core.database.ProductDao
import id.daffamachfud.minipos.core.database.ProductEntity
import id.daffamachfud.minipos.core.model.Cart
import id.daffamachfud.minipos.core.model.CartItem
import id.daffamachfud.minipos.core.model.Currency
import id.daffamachfud.minipos.core.model.Money
import id.daffamachfud.minipos.core.model.Product
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProductRepositoryImplTest {
    @Test
    fun getProducts_whenEmpty_returnsEmptyList() = runTest {
        val repository = ProductRepositoryImpl(FakeProductDao())

        assertTrue(repository.getProducts().isEmpty())
    }

    @Test
    fun getProducts_mapsEntitiesToDomainProducts() = runTest {
        val dao = FakeProductDao(
            ProductEntity(
                id = "p2",
                name = "Teh",
                priceAmount = 10_000,
                priceCurrency = "IDR",
                stock = 5,
            ),
            ProductEntity(
                id = "p1",
                name = "Kopi",
                priceAmount = 15_000,
                priceCurrency = "IDR",
                stock = 10,
            ),
        )
        val repository = ProductRepositoryImpl(dao)

        val products = repository.getProducts()

        assertEquals(
            listOf(
                Product(
                    id = "p1",
                    name = "Kopi",
                    price = Money(15_000, Currency.IDR),
                    stock = 10,
                ),
                Product(
                    id = "p2",
                    name = "Teh",
                    price = Money(10_000, Currency.IDR),
                    stock = 5,
                ),
            ),
            products,
        )
    }

    @Test
    fun getProduct_whenFound_mapsToDomainProduct() = runTest {
        val dao = FakeProductDao(
            ProductEntity(
                id = "p1",
                name = "Kopi",
                priceAmount = 15_000,
                priceCurrency = "USD",
                stock = 3,
            ),
        )
        val repository = ProductRepositoryImpl(dao)

        val product = repository.getProduct("p1")

        assertEquals(
            Product(
                id = "p1",
                name = "Kopi",
                price = Money(15_000, Currency.USD),
                stock = 3,
            ),
            product,
        )
    }

    @Test
    fun getProduct_whenMissing_returnsNull() = runTest {
        val repository = ProductRepositoryImpl(FakeProductDao())

        assertNull(repository.getProduct("missing"))
    }

    @Test
    fun seedIfEmpty_whenDatabaseEmpty_insertsCatalogProducts() = runTest {
        val repository = ProductRepositoryImpl(FakeProductDao())

        repository.seedIfEmpty()

        val products = repository.getProducts()
        assertEquals(4, products.size)
        assertEquals(
            listOf("Air Mineral", "Kopi Tubruk", "Roti Bakar", "Teh Manis"),
            products.map { it.name },
        )
        assertEquals(Money(15_000, Currency.IDR), products.first { it.id == "kopi-tubruk" }.price)
        assertEquals(20, products.first { it.id == "kopi-tubruk" }.stock)
    }

    @Test
    fun seedIfEmpty_whenDatabaseNotEmpty_keepsExistingProducts() = runTest {
        val dao = FakeProductDao(
            ProductEntity(
                id = "custom-1",
                name = "Produk Custom",
                priceAmount = 5_000,
                priceCurrency = "IDR",
                stock = 2,
            ),
        )
        val repository = ProductRepositoryImpl(dao)

        repository.seedIfEmpty()

        val products = repository.getProducts()
        assertEquals(1, products.size)
        assertEquals("custom-1", products.single().id)
        assertEquals("Produk Custom", products.single().name)
    }

    @Test
    fun decreaseStockForCart_whenEnough_reducesStock() = runTest {
        val dao = FakeProductDao(
            ProductEntity(
                id = "p1",
                name = "Kopi",
                priceAmount = 15_000,
                priceCurrency = "IDR",
                stock = 10,
            ),
            ProductEntity(
                id = "p2",
                name = "Teh",
                priceAmount = 10_000,
                priceCurrency = "IDR",
                stock = 5,
            ),
        )
        val repository = ProductRepositoryImpl(dao)
        val cart = Cart(
            items = listOf(
                CartItem(
                    productId = "p1",
                    name = "Kopi",
                    unitPrice = Money(15_000),
                    quantity = 3,
                ),
            ),
        )

        repository.decreaseStockForCart(cart)

        assertEquals(7, repository.getProduct("p1")?.stock)
        assertEquals(5, repository.getProduct("p2")?.stock)
    }

    @Test(expected = IllegalArgumentException::class)
    fun decreaseStockForCart_whenInsufficient_isRejected() = runTest {
        val dao = FakeProductDao(
            ProductEntity(
                id = "p1",
                name = "Kopi",
                priceAmount = 15_000,
                priceCurrency = "IDR",
                stock = 2,
            ),
        )
        val repository = ProductRepositoryImpl(dao)
        val cart = Cart(
            items = listOf(
                CartItem(
                    productId = "p1",
                    name = "Kopi",
                    unitPrice = Money(15_000),
                    quantity = 3,
                ),
            ),
        )

        repository.decreaseStockForCart(cart)
    }

    @Test(expected = IllegalArgumentException::class)
    fun decreaseStockForCart_whenProductMissing_isRejected() = runTest {
        val repository = ProductRepositoryImpl(FakeProductDao())
        val cart = Cart(
            items = listOf(
                CartItem(
                    productId = "p1",
                    name = "Kopi",
                    unitPrice = Money(15_000),
                    quantity = 1,
                ),
            ),
        )

        repository.decreaseStockForCart(cart)
    }

    private class FakeProductDao(
        vararg initial: ProductEntity,
    ) : ProductDao {
        private val items = initial.toMutableList()

        override suspend fun getAll(): List<ProductEntity> {
            return items.sortedBy { it.name }
        }

        override suspend fun getById(id: String): ProductEntity? {
            return items.find { it.id == id }
        }

        override suspend fun upsert(product: ProductEntity) {
            items.removeAll { it.id == product.id }
            items.add(product)
        }

        override suspend fun upsertAll(products: List<ProductEntity>) {
            products.forEach { upsert(it) }
        }

        override suspend fun decreaseStock(productId: String, quantity: Int): Int {
            val index = items.indexOfFirst { it.id == productId }
            val current = items.getOrNull(index)
            if (current == null || current.stock < quantity) {
                return 0
            }
            items[index] = current.copy(stock = current.stock - quantity)
            return 1
        }
    }
}
