package com.crochet.app.domain.vision

import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.abs
import kotlin.math.hypot
import kotlin.math.roundToInt

/**
 * Resultado de la detección de frecuencias fundamentales y conteo de puntos/vueltas.
 */
data class PeakDetectionResult(
    val stitchesPerRow: Int,
    val rows: Int,
    val totalStitches: Int,
    val dominantFreqX: Double,
    val dominantFreqY: Double
)

/**
 * Detector de picos espectrales dominantes (V3):
 * Analiza la matriz de magnitud de la FFT 2D filtrando:
 * - Bajas frecuencias centrales (radio < 4 ciclos: iluminación global y sombras).
 * - Altas frecuencias periféricas (> N / 3: ruido de sensor y pelusa del hilo).
 * Localiza los picos de máxima energía dentro de conos angulares de tolerancia (±15°)
 * alrededor de los ejes horizontal (u_max -> puntos por vuelta) y vertical (v_max -> vueltas).
 */
@Singleton
class PeakDetector @Inject constructor() {

    companion object {
        private const val MIN_CYCLES_RADIUS = 4
        private const val MAX_TILT_SLOPE = 0.27 // ~tan(15°) tolerancia ante inclinación manual
    }

    fun detectPeaks(spectrumData: Fft2DSpectrumData): PeakDetectionResult {
        val n = spectrumData.size
        val mag = spectrumData.magnitudeMatrix
        val maxFreq = (n / 3).coerceAtLeast(MIN_CYCLES_RADIUS + 1)

        // 1. Perfil espectral horizontal (eje u -> puntos por vuelta)
        // Integramos la energía máxima dentro de un cono ±15° alrededor de v = 0
        val horizEnergy = DoubleArray(maxFreq + 1)
        for (u in MIN_CYCLES_RADIUS..maxFreq) {
            val maxVOffset = (u * MAX_TILT_SLOPE).roundToInt().coerceAtLeast(2)
            var bestAtU = 0.0
            for (dv in -maxVOffset..maxVOffset) {
                val r = (dv + n) % n
                val value = mag[r * n + u]
                if (value > bestAtU) {
                    bestAtU = value
                }
            }
            horizEnergy[u] = bestAtU
        }

        // 2. Perfil espectral vertical (eje v -> número de vueltas)
        // Integramos la energía máxima dentro de un cono ±15° alrededor de u = 0
        val vertEnergy = DoubleArray(maxFreq + 1)
        for (v in MIN_CYCLES_RADIUS..maxFreq) {
            val maxUOffset = (v * MAX_TILT_SLOPE).roundToInt().coerceAtLeast(2)
            var bestAtV = 0.0
            for (du in -maxUOffset..maxUOffset) {
                val c = (du + n) % n
                val value = mag[v * n + c]
                if (value > bestAtV) {
                    bestAtV = value
                }
            }
            vertEnergy[v] = bestAtV
        }

        // 3. Localizar pico dominante con supresión de pendiente residual 1/f
        val uMax = findDominantPeakIndex(horizEnergy, MIN_CYCLES_RADIUS, maxFreq)
        val vMax = findDominantPeakIndex(vertEnergy, MIN_CYCLES_RADIUS, maxFreq)

        val stitchesPerRow = uMax.coerceAtLeast(1)
        val rows = vMax.coerceAtLeast(1)
        val totalStitches = stitchesPerRow * rows

        return PeakDetectionResult(
            stitchesPerRow = stitchesPerRow,
            rows = rows,
            totalStitches = totalStitches,
            dominantFreqX = stitchesPerRow.toDouble() / n.toDouble(),
            dominantFreqY = rows.toDouble() / n.toDouble()
        )
    }

    /**
     * Busca el índice de frecuencia con mayor energía real por encima de la línea base local,
     * evitando que restos de baja frecuencia dominen el conteo.
     */
    private fun findDominantPeakIndex(
        profile: DoubleArray,
        minIdx: Int,
        maxIdx: Int
    ): Int {
        var bestIdx = minIdx
        var bestScore = -1.0

        for (k in minIdx..maxIdx) {
            // Línea base local (promedio en vecindad alejada del pico)
            val left = (k - 4).coerceAtLeast(minIdx)
            val right = (k + 4).coerceAtMost(maxIdx)
            var sumNeighbors = 0.0
            var countNeighbors = 0
            for (j in left..right) {
                if (abs(j - k) >= 2) {
                    sumNeighbors += profile[j]
                    countNeighbors++
                }
            }
            val baseline = if (countNeighbors > 0) sumNeighbors / countNeighbors else 0.0
            val prominence = (profile[k] - baseline * 0.65).coerceAtLeast(0.0)

            // Priorizamos picos locales nítidos frente a pendientes monótonas
            val isLocalMax = (k == minIdx || profile[k] >= profile[k - 1]) &&
                (k == maxIdx || profile[k] >= profile[k + 1])

            val score = if (isLocalMax) prominence * 1.15 else prominence * 0.85
            if (score > bestScore) {
                bestScore = score
                bestIdx = k
            }
        }
        return bestIdx
    }
}
