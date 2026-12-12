package com.crochet.app.domain.vision

import android.graphics.Bitmap

/**
 * Resultado inmutable del pipeline completo de Visión Artificial (FFT 2D).
 */
data class StitchAnalysisResult(
    val rectifiedBitmap: Bitmap?,
    val spectrumBitmap: Bitmap?,
    val stitchesPerRow: Int,
    val rows: Int,
    val totalStitches: Int,
    val dominantFreqX: Double,
    val dominantFreqY: Double,
    val yarnMetersPerStitch: Double,
    val estimatedYarnMeters: Double,
    val processingTimeMs: Long,
    val referenceImagePath: String = "",
    val stitchType: String = "Medio Punto",
    val hookSizeMm: Double = 3.5
)
