package id.daffamachfud.minipos.core.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [ProductEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class MiniPosDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
}
