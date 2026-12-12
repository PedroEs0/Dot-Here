package com.crochet.app.domain.vision

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.PointF
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.hypot
import kotlin.math.roundToInt

/**
 * Rectificador de perspectiva por transformación homográfica de 4 puntos (V3).
 * Convierte un cuadrilátero arbitrario seleccionado por el usuario sobre la fotografía
 * en una vista ortogonal rectangular usando `android.graphics.Matrix.setPolyToPoly`.
 */
@Singleton
class PerspectiveCorrector @Inject constructor() {

    /**
     * Aplica rectificación homográfica a partir de 4 esquinas normalizadas [0f..1f]
     * ordenadas en sentido horario: [Top-Left, Top-Right, Bottom-Right, Bottom-Left].
     *
     * @param sourceBitmap Imagen fuente cargada en memoria.
     * @param normalizedCorners Lista de exactamente 4 puntos en rango [0f..1f].
     * @param maxOutputSide Dimensión máxima del lado mayor de la imagen rectificada.
     * @return Nuevo Bitmap rectangular ortogonal listo para preprocesamiento FFT.
     */
    fun rectifyPerspective(
        sourceBitmap: Bitmap,
        normalizedCorners: List<PointF>,
        maxOutputSide: Int = 512
    ): Bitmap {
        require(normalizedCorners.size == 4) {
            "Se requieren exactamente 4 puntos para la transformación homográfica."
        }

        val srcW = sourceBitmap.width.toFloat()
        val srcH = sourceBitmap.height.toFloat()

        // Convertir puntos normalizados a coordenadas reales en píxeles de la imagen
        val tl = PointF(normalizedCorners[0].x.coerceIn(0f, 1f) * srcW, normalizedCorners[0].y.coerceIn(0f, 1f) * srcH)
        val tr = PointF(normalizedCorners[1].x.coerceIn(0f, 1f) * srcW, normalizedCorners[1].y.coerceIn(0f, 1f) * srcH)
        val br = PointF(normalizedCorners[2].x.coerceIn(0f, 1f) * srcW, normalizedCorners[2].y.coerceIn(0f, 1f) * srcH)
        val bl = PointF(normalizedCorners[3].x.coerceIn(0f, 1f) * srcW, normalizedCorners[3].y.coerceIn(0f, 1f) * srcH)

        // Estimar ancho y alto promedio del área seleccionada para preservar la proporción física del tejido
        val widthTop = hypot((tr.x - tl.x).toDouble(), (tr.y - tl.y).toDouble())
        val widthBottom = hypot((br.x - bl.x).toDouble(), (br.y - bl.y).toDouble())
        val heightLeft = hypot((bl.x - tl.x).toDouble(), (bl.y - tl.y).toDouble())
        val heightRight = hypot((br.x - tr.x).toDouble(), (br.y - tr.y).toDouble())

        val rawOutW = maxOf(widthTop, widthBottom).coerceAtLeast(32.0)
        val rawOutH = maxOf(heightLeft, heightRight).coerceAtLeast(32.0)

        val scale = if (maxOf(rawOutW, rawOutH) > maxOutputSide) {
            maxOutputSide.toDouble() / maxOf(rawOutW, rawOutH)
        } else {
            1.0
        }

        val outW = (rawOutW * scale).roundToInt().coerceAtLeast(64)
        val outH = (rawOutH * scale).roundToInt().coerceAtLeast(64)

        // Arreglos origen (polígono inclinado) -> destino (rectángulo ortogonal)
        val srcPoly = floatArrayOf(
            tl.x, tl.y,
            tr.x, tr.y,
            br.x, br.y,
            bl.x, bl.y
        )
        val dstPoly = floatArrayOf(
            0f, 0f,
            outW.toFloat(), 0f,
            outW.toFloat(), outH.toFloat(),
            0f, outH.toFloat()
        )

        val homographyMatrix = Matrix()
        val mapped = homographyMatrix.setPolyToPoly(srcPoly, 0, dstPoly, 0, 4)

        val outputBitmap = Bitmap.createBitmap(outW, outH, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(outputBitmap)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)

        if (mapped) {
            canvas.drawBitmap(sourceBitmap, homographyMatrix, paint)
        } else {
            // Respaldo seguro si los puntos son colineales: recorte proporcional directo
            val fallbackRect = android.graphics.Rect(0, 0, sourceBitmap.width, sourceBitmap.height)
            val dstRect = android.graphics.Rect(0, 0, outW, outH)
            canvas.drawBitmap(sourceBitmap, fallbackRect, dstRect, paint)
        }

        return outputBitmap
    }
}
