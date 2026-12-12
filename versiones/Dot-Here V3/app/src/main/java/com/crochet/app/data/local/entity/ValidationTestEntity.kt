package com.crochet.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room (V3) que registra cada prueba de validación estadística comparando
 * el conteo manual real frente al conteo automático obtenido por la FFT 2D.
 */
@Entity(tableName = "validation_tests")
data class ValidationTestEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val sampleName: String,
    val imagePath: String,
    val manualStitches: Int,
    val manualRows: Int,
    val detectedStitches: Int,
    val detectedRows: Int,
    val stitchErrorPercent: Double,
    val rowErrorPercent: Double,
    val processingTimeMs: Long,
    val isWithinTolerance: Boolean,
    val createdAt: Long = System.currentTimeMillis()
)
