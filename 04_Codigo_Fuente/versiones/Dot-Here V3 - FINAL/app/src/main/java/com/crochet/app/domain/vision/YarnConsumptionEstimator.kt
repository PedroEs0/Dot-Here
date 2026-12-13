package com.crochet.app.domain.vision

import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.roundToInt

/**
 * Estimador y calibrador empírico de consumo de hilo para tejidos a crochet (V3).
 * Calcula el metraje estimado multiplicando el total de puntos detectados por el factor
 * empírico calibrable `yarnMetersPerStitch`, y permite recalibrar dicho factor con datos reales.
 */
@Singleton
class YarnConsumptionEstimator @Inject constructor() {

    companion object {
        const val DEFAULT_YARN_METERS_PER_STITCH = 0.035

        val DEFAULT_STITCH_TYPES = listOf(
            "Punto Bajo",
            "Medio Punto",
            "Punto Alto",
            "Vareta Doble"
        )

        fun defaultFactorForStitch(stitchType: String): Double {
            return when {
                stitchType.contains("Bajo", ignoreCase = true) -> 0.028
                stitchType.contains("Medio", ignoreCase = true) -> 0.035
                stitchType.contains("Alto", ignoreCase = true) -> 0.052
                stitchType.contains("Doble", ignoreCase = true) -> 0.075
                else -> DEFAULT_YARN_METERS_PER_STITCH
            }
        }
    }

    /**
     * Estima el consumo total de hilo en metros a partir del número total de puntos.
     */
    fun estimateYarnMeters(
        totalStitches: Int,
        yarnMetersPerStitch: Double = DEFAULT_YARN_METERS_PER_STITCH
    ): Double {
        if (totalStitches <= 0 || yarnMetersPerStitch <= 0.0) return 0.0
        val rawMeters = totalStitches * yarnMetersPerStitch
        // Redondeo limpio a 2 decimales
        return (rawMeters * 100.0).roundToInt() / 100.0
    }

    /**
     * Recalibra el factor empírico `yarnMetersPerStitch` cuando el usuario proporciona
     * la cantidad real de hilo gastado (en metros) y el conteo confirmado de puntos.
     */
    fun recalibrateMetersPerStitch(
        confirmedStitchesPerRow: Int,
        confirmedRows: Int,
        actualYarnMeters: Double,
        fallbackFactor: Double = DEFAULT_YARN_METERS_PER_STITCH
    ): Double {
        val total = confirmedStitchesPerRow * confirmedRows
        if (total <= 0 || actualYarnMeters <= 0.0) return fallbackFactor
        return (actualYarnMeters / total.toDouble()).coerceIn(0.005, 0.500)
    }
}
