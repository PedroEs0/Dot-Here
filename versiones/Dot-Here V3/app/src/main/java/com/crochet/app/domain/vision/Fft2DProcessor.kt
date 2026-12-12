package com.crochet.app.domain.vision

import android.graphics.Bitmap
import android.graphics.Color
import org.jtransforms.fft.DoubleFFT_2D
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.hypot
import kotlin.math.ln

/**
 * Resultado espectral de la Transformada Rápida de Fourier 2D:
 * - `magnitudeMatrix`: magnitudes lineales sin desplazar (índice [r * size + c]) para detección exacta.
 * - `spectrumBitmap`: representación visual centrada (fftshift) del espectro logarítmico log(1 + |F(u,v)|).
 */
data class Fft2DSpectrumData(
    val size: Int,
    val magnitudeMatrix: DoubleArray,
    val spectrumBitmap: Bitmap
)

/**
 * Procesador espectral 2D basado en `JTransforms` (`DoubleFFT_2D`) (V3).
 * Ejecuta la transformada directa real completa, calcula el espectro de magnitud
 * y genera la visualización centrada con escala logarítmica.
 */
@Singleton
class Fft2DProcessor @Inject constructor() {

    fun computeFft2D(preprocessed: PreprocessedImageData): Fft2DSpectrumData {
        val n = preprocessed.size
        val buffer = preprocessed.fftInputBuffer

        // Ejecutar FFT 2D real directa completa usando JTransforms
        val fft = DoubleFFT_2D(n.toLong(), n.toLong())
        fft.realForwardFull(buffer)

        val total = n * n
        val magnitude = DoubleArray(total)
        val logShifted = DoubleArray(total)

        val half = n / 2
        var maxLogVal = 1e-9

        // Calcular magnitud |F(u,v)| = sqrt(Re^2 + Im^2) y desplazar cuadrantes (fftshift)
        for (r in 0 until n) {
            val fftRowOffset = r * 2 * n
            val magRowOffset = r * n
            val shiftedR = (r + half) % n
            val shiftedRowOffset = shiftedR * n

            for (c in 0 until n) {
                val re = buffer[fftRowOffset + 2 * c]
                val im = buffer[fftRowOffset + 2 * c + 1]
                val mag = hypot(re, im)
                magnitude[magRowOffset + c] = mag

                val logVal = ln(1.0 + mag)
                val shiftedC = (c + half) % n
                logShifted[shiftedRowOffset + shiftedC] = logVal
                if (logVal > maxLogVal) {
                    maxLogVal = logVal
                }
            }
        }

        // Generar Bitmap visual del espectro logarítmico centrado
        val spectrumBitmap = buildSpectrumBitmap(logShifted, n, maxLogVal)

        return Fft2DSpectrumData(
            size = n,
            magnitudeMatrix = magnitude,
            spectrumBitmap = spectrumBitmap
        )
    }

    /**
     * Renderiza un mapa de calor de alto contraste (azul oscuro -> terracota -> blanco)
     * para resaltar visualmente los picos armónicos del tejido en la pantalla de resultados.
     */
    private fun buildSpectrumBitmap(
        logShifted: DoubleArray,
        n: Int,
        maxLogVal: Double
    ): Bitmap {
        val total = n * n
        val pixels = IntArray(total)
        val invMax = if (maxLogVal > 0.0) 1.0 / maxLogVal else 1.0

        for (i in 0 until total) {
            val norm = (logShifted[i] * invMax).coerceIn(0.0, 1.0)
            pixels[i] = spectrumColor(norm)
        }

        val fullBmp = Bitmap.createBitmap(n, n, Bitmap.Config.ARGB_8888)
        fullBmp.setPixels(pixels, 0, n, 0, 0, n, n)

        // Si el tamaño de FFT supera 256, reducimos suavemente la miniatura visual a 256x256
        // para ahorrar memoria en Compose manteniendo nítida la gráfica espectral.
        return if (n > 256) {
            val preview = Bitmap.createScaledBitmap(fullBmp, 256, 256, true)
            if (preview !== fullBmp && !fullBmp.isRecycled) {
                fullBmp.recycle()
            }
            preview
        } else {
            fullBmp
        }
    }

    private fun spectrumColor(t: Double): Int {
        return when {
            t < 0.35 -> {
                val k = (t / 0.35).toFloat()
                Color.rgb(
                    (14 + 46 * k).toInt(),
                    (12 + 18 * k).toInt(),
                    (32 + 68 * k).toInt()
                )
            }
            t < 0.72 -> {
                val k = ((t - 0.35) / 0.37).toFloat()
                Color.rgb(
                    (60 + 165 * k).toInt(),
                    (30 + 75 * k).toInt(),
                    (100 - 55 * k).toInt()
                )
            }
            else -> {
                val k = ((t - 0.72) / 0.28).toFloat()
                Color.rgb(
                    (225 + 30 * k).toInt().coerceIn(0, 255),
                    (105 + 150 * k).toInt().coerceIn(0, 255),
                    (45 + 210 * k).toInt().coerceIn(0, 255)
                )
            }
        }
    }
}
