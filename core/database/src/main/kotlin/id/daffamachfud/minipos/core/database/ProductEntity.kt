package id.daffamachfud.minipos.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: String,
    val name: String,
    val priceAmount: Long,
    val priceCurrency: String,
    val stock: Int,
)
