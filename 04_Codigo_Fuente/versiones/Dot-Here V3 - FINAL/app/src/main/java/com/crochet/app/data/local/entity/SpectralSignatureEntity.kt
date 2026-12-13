package com.crochet.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room (V3) que almacena la firma espectral y el factor empírico de consumo de hilo
 * de un patrón o muestra de tejido calibrada por el artesano.
 */
@Entity(tableName = "spectral_signatures")
data class SpectralSignatureEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val modelName: String,
    val stitchType: String,
    val hookSizeMm: Double,
    val dominantFreqX: Double,
    val dominantFreqY: Double,
    val yarnMetersPerStitch: Double = 0.035,
    val referenceImagePath: String,
    val createdAt: Long = System.currentTimeMillis()
)
