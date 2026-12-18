package id.daffamachfud.minipos.core.database

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ProductDaoTest {
    private lateinit var database: MiniPosDatabase
    private lateinit var productDao: ProductDao

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(
            context,
            MiniPosDatabase::class.java,
        )
            .allowMainThreadQueries()
            .build()
        productDao = database.productDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun getAll_whenEmpty_returnsEmptyList() = runTest {
        val products = productDao.getAll()

        assertTrue(products.isEmpty())
    }

    @Test
    fun upsert_thenGetById_returnsStoredProduct() = runTest {
        val product = productEntity(
            id = "p1",
            name = "Kopi",
            priceAmount = 15_000,
            stock = 10,
        )

        productDao.upsert(product)

        assertEquals(product, productDao.getById("p1"))
    }

    @Test
    fun getById_whenMissing_returnsNull() = runTest {
        assertNull(productDao.getById("missing"))
    }

    @Test
    fun upsert_sameId_replacesExistingRow() = runTest {
        productDao.upsert(
            productEntity(id = "p1", name = "Kopi", priceAmount = 15_000, stock = 10),
        )
        productDao.upsert(
            productEntity(id = "p1", name = "Kopi Susu", priceAmount = 18_000, stock = 7),
        )

        val stored = productDao.getById("p1")

        assertEquals("Kopi Susu", stored?.name)
        assertEquals(18_000L, stored?.priceAmount)
        assertEquals(7, stored?.stock)
    }

    @Test
    fun getAll_returnsProductsOrderedByName() = runTest {
        productDao.upsertAll(
            listOf(
                productEntity(id = "p2", name = "Teh", priceAmount = 10_000, stock = 5),
                productEntity(id = "p1", name = "Kopi", priceAmount = 15_000, stock = 10),
            ),
        )

        val products = productDao.getAll()

        assertEquals(listOf("Kopi", "Teh"), products.map { it.name })
    }

    @Test
    fun decreaseStock_whenEnough_reducesStockAndReturnsOne() = runTest {
        productDao.upsert(productEntity(id = "p1", name = "Kopi", priceAmount = 15_000, stock = 10))

        val updatedRows = productDao.decreaseStock(productId = "p1", quantity = 3)

        assertEquals(1, updatedRows)
        assertEquals(7, productDao.getById("p1")?.stock)
    }

    @Test
    fun decreaseStock_whenNotEnough_keepsStockAndReturnsZero() = runTest {
        productDao.upsert(productEntity(id = "p1", name = "Kopi", priceAmount = 15_000, stock = 2))

        val updatedRows = productDao.decreaseStock(productId = "p1", quantity = 3)

        assertEquals(0, updatedRows)
        assertEquals(2, productDao.getById("p1")?.stock)
    }

    private fun productEntity(
        id: String,
        name: String,
        priceAmount: Long,
        stock: Int,
        priceCurrency: String = "IDR",
    ): ProductEntity {
        return ProductEntity(
            id = id,
            name = name,
            priceAmount = priceAmount,
            priceCurrency = priceCurrency,
            stock = stock,
        )
    }
}
