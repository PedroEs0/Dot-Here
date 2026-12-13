package com.crochet.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.crochet.app.data.local.dao.MaterialDao
import com.crochet.app.data.local.dao.ProductDao
import com.crochet.app.data.local.dao.TagDao
import com.crochet.app.data.local.dao.VisionDao
import com.crochet.app.data.local.entity.*

/**
 * Base de datos SQLite Room de Dot-Here.
 * Soporta inventario de insumos (V1), catálogo de productos (V2)
 * y módulo de visión artificial por FFT 2D / validación (V3).
 */
@Database(
    entities = [
        MaterialEntity::class,
        TagEntity::class,
        MaterialTagCrossRef::class,
        ProductEntity::class,
        ProductMaterialCrossRef::class,
        ProductTagCrossRef::class,
        SpectralSignatureEntity::class,
        ValidationTestEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun materialDao(): MaterialDao
    abstract fun tagDao(): TagDao
    abstract fun productDao(): ProductDao
    abstract fun visionDao(): VisionDao
}
