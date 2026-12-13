package com.crochet.app.domain.vision

import android.graphics.Bitmap
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.PI
import kotlin.math.cos

/**
 * Datos preprocesados listos para alimentar a JTransforms `DoubleFFT_2D`.
 * El arreglo `fftInputBuffer` tiene tamaño `size * 2 * size` con las primeras
 * `size * size` posiciones llenas con la señal real centrada y enventanada.
 */
data class PreprocessedImageData(
    val size: Int,
    val fftInputBuffer: DoubleArray
)

/**
 * Preprocesador de imágenes textiles para análisis espectral (V3):
 * 1. Redimensiona la región rectificada a una matriz cuadrada potencia de 2 (N x N).
 * 2. Convierte a escala de grises por luminancia perceptual (Rec. 601).
 * 3. Aplica filtro pasa-altas espacial mediante sustracción de iluminación local (tabla de área sumada)
 *    y eliminación de la componente DC global (media).
 * 4. Aplica ventana bidimensional de Hann para suprimir fugas espectrales en los bordes.
 * 5. Recicla inmediatamente cualquier Bitmap intermedio para proteger la memoria RAM.
 */
@Singleton
class ImagePreprocessor @Inject constructor() {

    companion object {
        const val DEFAULT_FFT_SIZE = 512
    }

    fun preprocess(
        rectifiedBitmap: Bitmap,
        targetSize: Int = DEFAULT_FFT_SIZE
    ): PreprocessedImageData {
        require(targetSize > 0 && (targetSize and (targetSize - 1)) == 0) {
            "El tamaño para la FFT 2D debe ser potencia de 2 (ej. 256 o 512)."
        }

        // Paso 1: Redimensionar a potencia de 2 (N x N)
        val needScale = rectifiedBitmap.width != targetSize || rectifiedBitmap.height != targetSize
        val workingBitmap = if (needScale) {
            Bitmap.createScaledBitmap(rectifiedBitmap, targetSize, targetSize, true)
        } else {
            rectifiedBitmap
        }

        val totalPixels = targetSize * targetSize
        val pixels = IntArray(totalPixels)
        try {
            workingBitmap.getPixels(pixels, 0, targetSize, 0, 0, targetSize, targetSize)
        } finally {
            // Reciclar Bitmap intermedio escalado si se creó una instancia nueva
            if (needScale && workingBitmap !== rectifiedBitmap && !workingBitmap.isRecycled) {
                workingBitmap.recycle()
            }
        }

        // Paso 2: Conversión a luminancia (escala de grises)
        val gray = DoubleArray(totalPixels)
        var globalSum = 0.0
        for (i in 0 until totalPixels) {
            val c = pixels[i]
            val r = (c shr 16) and 0xFF
            val g = (c shr 8) and 0xFF
            val b = c and 0xFF
            val lum = (0.299 * r + 0.587 * g + 0.114 * b) / 255.0
            gray[i] = lum
            globalSum += lum
        }

        // Paso 3: Filtro pasa-banda espacial (remoción de sombras de baja frecuencia mediante
        // imagen integral local + sustracción de media global DC)
        val localFiltered = removeLowFrequencyIllumination(gray, targetSize, windowRadius = targetSize / 12)

        var filteredMean = 0.0
        for (i in 0 until totalPixels) {
            filteredMean += localFiltered[i]
        }
        filteredMean /= totalPixels.toDouble()

        // Paso 4: Preparar buffer plano para DoubleFFT_2D.realForwardFull (tamaño N * 2 * N)
        // aplicando la ventana de Hann 2D: w(n) = 0.5 * (1 - cos(2 * pi * n / (N - 1)))
        val fftBuffer = DoubleArray(targetSize * 2 * targetSize)
        val denom = (targetSize - 1).coerceAtLeast(1).toDouble()
        val hann1D = DoubleArray(targetSize) { n ->
            0.5 * (1.0 - cos(2.0 * PI * n / denom))
        }

        for (y in 0 until targetSize) {
            val wy = hann1D[y]
            val rowOffset = y * targetSize
            for (x in 0 until targetSize) {
                val idx = rowOffset + x
                val centered = localFiltered[idx] - filteredMean
                fftBuffer[idx] = centered * wy * hann1D[x]
            }
        }

        return PreprocessedImageData(
            size = targetSize,
            fftInputBuffer = fftBuffer
        )
    }

    /**
     * Sustrae la media local en una ventana amplia usando una imagen integral O(N^2)
     * para atenuar gradientes de iluminación/sombras sin alterar la periodicidad de los puntos.
     */
    private fun removeLowFrequencyIllumination(
        gray: DoubleArray,
        size: Int,
        windowRadius: Int
    ): DoubleArray {
        val radius = windowRadius.coerceAtLeast(8)
        val integral = DoubleArray((size + 1) * (size + 1))
        val stride = size + 1

        for (y in 1..size) {
            var rowAcc = 0.0
            val srcRow = (y - 1) * size
            val dstRow = y * stride
            val prevRow = (y - 1) * stride
            for (x in 1..size) {
                rowAcc += gray[srcRow + (x - 1)]
                integral[dstRow + x] = integral[prevRow + x] + rowAcc
            }
        }

        val out = DoubleArray(size * size)
        for (y in 0 until size) {
            val y1 = (y - radius).coerceAtLeast(0)
            val y2 = (y + radius + 1).coerceAtMost(size)
            val rowOffset = y * size
            for (x in 0 until size) {
                val x1 = (x - radius).coerceAtLeast(0)
                val x2 = (x + radius + 1).coerceAtMost(size)
                val area = ((x2 - x1) * (y2 - y1)).toDouble()
                val sum = integral[y2 * stride + x2] -
                    integral[y1 * stride + x2] -
                    integral[y2 * stride + x1] +
                    integral[y1 * stride + x1]
                val localMean = sum / area
                out[rowOffset + x] = gray[rowOffset + x] - localMean
            }
        }
        return out
    }
}
