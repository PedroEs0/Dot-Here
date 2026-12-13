package com.crochet.app.ui.vision

import android.graphics.Bitmap
import android.graphics.PointF
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crochet.app.data.local.entity.SpectralSignatureEntity
import com.crochet.app.data.local.entity.ValidationTestEntity
import com.crochet.app.domain.model.Product
import com.crochet.app.domain.repository.ProductRepository
import com.crochet.app.domain.repository.VisionRepository
import com.crochet.app.domain.vision.Fft2DProcessor
import com.crochet.app.domain.vision.ImagePreprocessor
import com.crochet.app.domain.vision.PeakDetector
import com.crochet.app.domain.vision.PerspectiveCorrector
import com.crochet.app.domain.vision.StitchAnalysisResult
import com.crochet.app.domain.vision.YarnConsumptionEstimator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject
import kotlin.math.abs

/**
 * Métricas estadísticas consolidadas para la herramienta de evaluación de tesis.
 */
data class ValidationStats(
    val totalSamples: Int = 0,
    val withinToleranceCount: Int = 0,
    val withinTolerancePercent: Double = 0.0,
    val averageStitchErrorPercent: Double = 0.0,
    val averageRowErrorPercent: Double = 0.0,
    val averageProcessingTimeMs: Long = 0L
)

/**
 * Estado unificado de la UI para el módulo de Visión Artificial (V3).
 */
data class VisionUiState(
    val selectedImageUri: Uri? = null,
    val selectedImagePath: String? = null,
    val imageAspectRatio: Float = 1f,
    val corners: List<PointF> = defaultCorners(),
    val selectedStitchType: String = "Medio Punto",
    val selectedSignature: SpectralSignatureEntity? = null,
    val isAnalyzing: Boolean = false,
    val analysisError: String? = null,
    val latestResult: StitchAnalysisResult? = null,
    val spectralSignatures: List<SpectralSignatureEntity> = emptyList(),
    val savedProducts: List<Product> = emptyList(),
    val validationTests: List<ValidationTestEntity> = emptyList(),
    val validationStats: ValidationStats = ValidationStats(),
    val isRunningValidationTest: Boolean = false,
    val feedbackMessage: String? = null
) {
    companion object {
        fun defaultCorners(): List<PointF> = listOf(
            PointF(0.12f, 0.12f), // Superior Izquierda (TL)
            PointF(0.88f, 0.12f), // Superior Derecha (TR)
            PointF(0.88f, 0.88f), // Inferior Derecha (BR)
            PointF(0.12f, 0.88f)  // Inferior Izquierda (BL)
        )
    }
}

/**
 * ViewModel para el módulo de Visión Artificial Offline (V3):
 * coordina captura, corrección homográfica, FFT 2D en `Dispatchers.Default`,
 * estimación/calibración de hilo y evaluación estadística del error.
 */
@HiltViewModel
class VisionViewModel @Inject constructor(
    private val visionRepository: VisionRepository,
    private val productRepository: ProductRepository,
    private val perspectiveCorrector: PerspectiveCorrector,
    private val imagePreprocessor: ImagePreprocessor,
    private val fft2DProcessor: Fft2DProcessor,
    private val peakDetector: PeakDetector,
    private val yarnConsumptionEstimator: YarnConsumptionEstimator
) : ViewModel() {

    private val _localState = MutableStateFlow(VisionUiState())

    val uiState: StateFlow<VisionUiState> = combine(
        _localState,
        visionRepository.latestAnalysisResult,
        visionRepository.getAllSpectralSignatures(),
        visionRepository.getAllValidationTests(),
        productRepository.getProductsWithDetails("")
    ) { local, latestResult, signatures, tests, products ->
        local.copy(
            latestResult = latestResult,
            spectralSignatures = signatures,
            savedProducts = products.filter { it.hasAnyImage },
            validationTests = tests,
            validationStats = computeValidationStats(tests)
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = VisionUiState()
    )

    fun createCameraUri(): Uri = visionRepository.createTempCameraUri()

    /**
     * Carga una foto ya guardada en almacenamiento interno (por ejemplo desde un Producto V2).
     */
    fun onImageFromPath(imagePath: String) {
        val file = File(imagePath)
        if (file.exists()) {
            onImageSelected(Uri.fromFile(file))
        } else {
            _localState.update {
                it.copy(analysisError = "No se encontró el archivo de imagen del producto.")
            }
        }
    }

    /**
     * Procesa la foto seleccionada desde cámara o galería: la comprime en filesDir/vision/
     * (máx 1024 px, JPEG 80 %) y calcula su relación de aspecto para encuadrar el Canvas.
     */
    fun onImageSelected(uri: Uri) {
        viewModelScope.launch {
            _localState.update { it.copy(analysisError = null, feedbackMessage = null) }
            val savedPath = visionRepository.saveVisionImageFromUri(uri, prefix = "capture")
            if (savedPath == null) {
                _localState.update {
                    it.copy(analysisError = "No se pudo cargar la imagen seleccionada.")
                }
                return@launch
            }

            val savedUri = Uri.fromFile(File(savedPath))
            val ratio = withContext(Dispatchers.IO) {
                val bmp = visionRepository.decodeScaledBitmap(savedUri, maxDimension = 512)
                val r = if (bmp != null && bmp.height > 0) {
                    (bmp.width.toFloat() / bmp.height.toFloat()).coerceIn(0.4f, 2.5f)
                } else {
                    1f
                }
                bmp?.let { if (!it.isRecycled) it.recycle() }
                r
            }

            _localState.update {
                it.copy(
                    selectedImageUri = savedUri,
                    selectedImagePath = savedPath,
                    imageAspectRatio = ratio,
                    corners = VisionUiState.defaultCorners(),
                    analysisError = null
                )
            }
        }
    }

    fun updateCorner(index: Int, normalizedPoint: PointF) {
        if (index !in 0..3) return
        val clamped = PointF(
            normalizedPoint.x.coerceIn(0.02f, 0.98f),
            normalizedPoint.y.coerceIn(0.02f, 0.98f)
        )
        _localState.update { state ->
            val updated = state.corners.toMutableList()
            updated[index] = clamped
            state.copy(corners = updated)
        }
    }

    fun resetCorners() {
        _localState.update { it.copy(corners = VisionUiState.defaultCorners()) }
    }

    fun clearSelectedImage() {
        _localState.update {
            it.copy(
                selectedImageUri = null,
                selectedImagePath = null,
                corners = VisionUiState.defaultCorners(),
                analysisError = null
            )
        }
    }

    fun onStitchTypeSelected(stitchType: String) {
        _localState.update { it.copy(selectedStitchType = stitchType) }
    }

    fun onSignatureSelected(signature: SpectralSignatureEntity?) {
        _localState.update {
            it.copy(
                selectedSignature = signature,
                selectedStitchType = signature?.stitchType ?: it.selectedStitchType
            )
        }
    }

    fun clearFeedbackMessage() {
        _localState.update { it.copy(feedbackMessage = null, analysisError = null) }
    }

    /**
     * Ejecuta el pipeline matemático completo de Visión Artificial dentro de Dispatchers.Default:
     * 1. Carga controlada y rectificación homográfica de 4 puntos.
     * 2. Preprocesamiento (grises, filtro pasa-banda, resta DC, Hann 2D, 512x512).
     * 3. Transformada Rápida de Fourier 2D (JTransforms DoubleFFT_2D) y mapa espectral.
     * 4. Detección de picos dominantes u_max y v_max y estimación de consumo de hilo.
     */
    fun analyzeSelectedTissue(onSuccess: () -> Unit) {
        val currentState = _localState.value
        val imageUri = currentState.selectedImageUri ?: return
        val cornersSnapshot = currentState.corners.map { PointF(it.x, it.y) }
        val stitchType = currentState.selectedStitchType
        val activeSignature = currentState.selectedSignature

        viewModelScope.launch {
            _localState.update { it.copy(isAnalyzing = true, analysisError = null) }

            try {
                val result = withContext(Dispatchers.Default) {
                    val startMs = System.currentTimeMillis()

                    // Cargar imagen comprimida en memoria de forma segura (<= 1024px)
                    val sourceBitmap = visionRepository.decodeScaledBitmap(imageUri, maxDimension = 1024)
                        ?: throw IllegalStateException("No fue posible decodificar la imagen del tejido.")

                    val rectifiedBitmap: Bitmap
                    try {
                        // Paso 1: Rectificación homográfica de 4 puntos
                        rectifiedBitmap = perspectiveCorrector.rectifyPerspective(
                            sourceBitmap = sourceBitmap,
                            normalizedCorners = cornersSnapshot,
                            maxOutputSide = 512
                        )
                    } finally {
                        // Reciclaje inmediato de la imagen original pesada
                        if (!sourceBitmap.isRecycled) {
                            sourceBitmap.recycle()
                        }
                    }

                    // Paso 2: Preprocesamiento (escala de grises, pasa-banda, DC y ventana Hann 2D)
                    val preprocessed = imagePreprocessor.preprocess(
                        rectifiedBitmap = rectifiedBitmap,
                        targetSize = ImagePreprocessor.DEFAULT_FFT_SIZE
                    )

                    // Paso 3: FFT 2D con JTransforms + espectro logarítmico
                    val spectrumData = fft2DProcessor.computeFft2D(preprocessed)

                    // Paso 4: Detección de picos espectrales dominantes fx, fy
                    val peakResult = peakDetector.detectPeaks(spectrumData)

                    // Paso 5: Factor de consumo de hilo (de firma calibrada o valor base del punto)
                    val latestDbSignature = activeSignature
                        ?: visionRepository.getLatestSignatureByStitchType(stitchType)

                    val yarnFactor = latestDbSignature?.yarnMetersPerStitch
                        ?: YarnConsumptionEstimator.defaultFactorForStitch(stitchType)

                    val estimatedMeters = yarnConsumptionEstimator.estimateYarnMeters(
                        totalStitches = peakResult.totalStitches,
                        yarnMetersPerStitch = yarnFactor
                    )

                    // Guardar recorte rectificado comprimido en filesDir/vision/ para trazabilidad
                    val refPath = visionRepository.saveVisionBitmap(rectifiedBitmap, prefix = "rect")
                        ?: currentState.selectedImagePath.orEmpty()

                    val elapsedMs = (System.currentTimeMillis() - startMs).coerceAtLeast(1L)

                    StitchAnalysisResult(
                        rectifiedBitmap = rectifiedBitmap,
                        spectrumBitmap = spectrumData.spectrumBitmap,
                        stitchesPerRow = peakResult.stitchesPerRow,
                        rows = peakResult.rows,
                        totalStitches = peakResult.totalStitches,
                        dominantFreqX = peakResult.dominantFreqX,
                        dominantFreqY = peakResult.dominantFreqY,
                        yarnMetersPerStitch = yarnFactor,
                        estimatedYarnMeters = estimatedMeters,
                        processingTimeMs = elapsedMs,
                        referenceImagePath = refPath,
                        stitchType = stitchType,
                        hookSizeMm = latestDbSignature?.hookSizeMm ?: 3.5
                    )
                }

                visionRepository.setLatestAnalysisResult(result)
                _localState.update { it.copy(isAnalyzing = false) }
                onSuccess()
            } catch (e: Exception) {
                e.printStackTrace()
                _localState.update {
                    it.copy(
                        isAnalyzing = false,
                        analysisError = "Error al analizar tejido: ${e.localizedMessage ?: "verifica la imagen"}"
                    )
                }
            }
        }
    }

    /**
     * Guarda una calibración manual ingresada por el artesano en `spectral_signatures`
     * y actualiza el resultado actual con el nuevo factor empírico de hilo.
     */
    fun saveManualCalibration(
        modelName: String,
        stitchType: String,
        hookSizeMm: Double,
        correctedStitchesPerRow: Int,
        correctedRows: Int,
        actualYarnMeters: Double?
    ) {
        val currentResult = visionRepository.latestAnalysisResult.value ?: return
        viewModelScope.launch {
            val safeStitches = correctedStitchesPerRow.coerceAtLeast(1)
            val safeRows = correctedRows.coerceAtLeast(1)
            val total = safeStitches * safeRows

            val newFactor = if (actualYarnMeters != null && actualYarnMeters > 0.0) {
                yarnConsumptionEstimator.recalibrateMetersPerStitch(
                    confirmedStitchesPerRow = safeStitches,
                    confirmedRows = safeRows,
                    actualYarnMeters = actualYarnMeters,
                    fallbackFactor = currentResult.yarnMetersPerStitch
                )
            } else {
                currentResult.yarnMetersPerStitch
            }

            val updatedMeters = yarnConsumptionEstimator.estimateYarnMeters(total, newFactor)

            // Actualizar estado actual visible en pantalla de resultados
            visionRepository.setLatestAnalysisResult(
                currentResult.copy(
                    stitchesPerRow = safeStitches,
                    rows = safeRows,
                    totalStitches = total,
                    yarnMetersPerStitch = newFactor,
                    estimatedYarnMeters = updatedMeters,
                    stitchType = stitchType,
                    hookSizeMm = hookSizeMm
                )
            )

            // Guardar firma espectral persistente en Room (filesDir/vision/)
            val signature = SpectralSignatureEntity(
                modelName = modelName.trim().ifBlank { "Muestra $stitchType" },
                stitchType = stitchType,
                hookSizeMm = hookSizeMm,
                dominantFreqX = currentResult.dominantFreqX,
                dominantFreqY = currentResult.dominantFreqY,
                yarnMetersPerStitch = newFactor,
                referenceImagePath = currentResult.referenceImagePath
            )
            visionRepository.saveSpectralSignature(signature)

            _localState.update {
                it.copy(
                    feedbackMessage = "Calibración guardada (${String.format("%.4f", newFactor)} m/punto)"
                )
            }
        }
    }

    /**
     * Ejecuta el pipeline FFT 2D sobre una muestra de validación comparándola contra
     * el conteo manual real y almacena las métricas de error en `validation_tests`.
     */
    fun runAndSaveValidationTest(
        sampleName: String,
        imageUri: Uri,
        manualStitches: Int,
        manualRows: Int
    ) {
        if (manualStitches <= 0 || manualRows <= 0) {
            _localState.update {
                it.copy(feedbackMessage = "El conteo manual debe ser mayor a 0.")
            }
            return
        }

        viewModelScope.launch {
            _localState.update { it.copy(isRunningValidationTest = true, feedbackMessage = null) }
            try {
                val savedPath = visionRepository.saveVisionImageFromUri(imageUri, prefix = "val")
                    ?: throw IllegalStateException("No se pudo guardar la imagen de validación.")

                val savedUri = Uri.fromFile(File(savedPath))

                val entity = withContext(Dispatchers.Default) {
                    val startMs = System.currentTimeMillis()
                    val sourceBitmap = visionRepository.decodeScaledBitmap(savedUri, maxDimension = 1024)
                        ?: throw IllegalStateException("No se pudo decodificar la muestra.")

                    val rectified: Bitmap
                    var spectrumBmp: Bitmap? = null
                    try {
                        // Rectificación estándar con margen de encuadre centrado (90 % interior)
                        val defaultBox = listOf(
                            PointF(0.05f, 0.05f),
                            PointF(0.95f, 0.05f),
                            PointF(0.95f, 0.95f),
                            PointF(0.05f, 0.95f)
                        )
                        rectified = perspectiveCorrector.rectifyPerspective(
                            sourceBitmap = sourceBitmap,
                            normalizedCorners = defaultBox,
                            maxOutputSide = 512
                        )
                    } finally {
                        if (!sourceBitmap.isRecycled) sourceBitmap.recycle()
                    }

                    try {
                        val preprocessed = imagePreprocessor.preprocess(
                            rectifiedBitmap = rectified,
                            targetSize = ImagePreprocessor.DEFAULT_FFT_SIZE
                        )
                        val spectrumData = fft2DProcessor.computeFft2D(preprocessed)
                        spectrumBmp = spectrumData.spectrumBitmap
                        val peakResult = peakDetector.detectPeaks(spectrumData)
                        val elapsedMs = (System.currentTimeMillis() - startMs).coerceAtLeast(1L)

                        val stitchErr = abs(peakResult.stitchesPerRow - manualStitches) /
                            manualStitches.toDouble() * 100.0
                        val rowErr = abs(peakResult.rows - manualRows) /
                            manualRows.toDouble() * 100.0
                        val withinTol = stitchErr <= 10.0 && rowErr <= 10.0

                        ValidationTestEntity(
                            sampleName = sampleName.trim().ifBlank { "Muestra de Prueba" },
                            imagePath = savedPath,
                            manualStitches = manualStitches,
                            manualRows = manualRows,
                            detectedStitches = peakResult.stitchesPerRow,
                            detectedRows = peakResult.rows,
                            stitchErrorPercent = stitchErr,
                            rowErrorPercent = rowErr,
                            processingTimeMs = elapsedMs,
                            isWithinTolerance = withinTol
                        )
                    } finally {
                        // Reciclaje estricto de todos los Bitmaps intermedios en validación por lotes
                        if (!rectified.isRecycled) rectified.recycle()
                        spectrumBmp?.let { if (!it.isRecycled) it.recycle() }
                    }
                }

                visionRepository.saveValidationTest(entity)
                _localState.update {
                    it.copy(
                        isRunningValidationTest = false,
                        feedbackMessage = if (entity.isWithinTolerance) {
                            "Prueba registrada: DENTRO DE TOLERANCIA (${String.format("%.1f", entity.stitchErrorPercent)}% error)"
                        } else {
                            "Prueba registrada: FUERA DE TOLERANCIA (${String.format("%.1f", entity.stitchErrorPercent)}% error)"
                        }
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _localState.update {
                    it.copy(
                        isRunningValidationTest = false,
                        feedbackMessage = "Error en validación: ${e.localizedMessage ?: "fallo de análisis"}"
                    )
                }
            }
        }
    }

    fun deleteValidationTest(id: Long) {
        viewModelScope.launch {
            visionRepository.deleteValidationTest(id)
        }
    }

    fun deleteSpectralSignature(id: Long) {
        viewModelScope.launch {
            visionRepository.deleteSpectralSignature(id)
        }
    }

    private fun computeValidationStats(tests: List<ValidationTestEntity>): ValidationStats {
        if (tests.isEmpty()) return ValidationStats()
        val total = tests.size
        val approved = tests.count { it.isWithinTolerance }
        val approvedPct = (approved.toDouble() / total.toDouble()) * 100.0
        val avgStitchErr = tests.map { it.stitchErrorPercent }.average()
        val avgRowErr = tests.map { it.rowErrorPercent }.average()
        val avgTime = tests.map { it.processingTimeMs }.average().toLong()
        return ValidationStats(
            totalSamples = total,
            withinToleranceCount = approved,
            withinTolerancePercent = approvedPct,
            averageStitchErrorPercent = avgStitchErr,
            averageRowErrorPercent = avgRowErr,
            averageProcessingTimeMs = avgTime
        )
    }
}
