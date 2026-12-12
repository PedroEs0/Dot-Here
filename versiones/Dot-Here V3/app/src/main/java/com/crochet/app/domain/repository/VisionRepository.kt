package com.crochet.app.domain.repository

import android.graphics.Bitmap
import android.net.Uri
import com.crochet.app.data.local.entity.SpectralSignatureEntity
import com.crochet.app.data.local.entity.ValidationTestEntity
import com.crochet.app.domain.vision.StitchAnalysisResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

/**
 * Contrato de repositorio para la Versión 3 (Visión Artificial FFT 2D,
 * firmas espectrales calibradas y validación estadística del error).
 */
interface VisionRepository {
    val latestAnalysisResult: StateFlow<StitchAnalysisResult?>
    fun setLatestAnalysisResult(result: StitchAnalysisResult?)

    fun getAllSpectralSignatures(): Flow<List<SpectralSignatureEntity>>
    suspend fun getLatestSignatureByStitchType(stitchType: String): SpectralSignatureEntity?
    suspend fun saveSpectralSignature(signature: SpectralSignatureEntity): Long
    suspend fun updateSpectralSignature(signature: SpectralSignatureEntity)
    suspend fun deleteSpectralSignature(id: Long)

    fun getAllValidationTests(): Flow<List<ValidationTestEntity>>
    suspend fun saveValidationTest(test: ValidationTestEntity): Long
    suspend fun deleteValidationTest(id: Long)
    suspend fun clearAllValidationTests()

    suspend fun saveVisionImageFromUri(sourceUri: Uri, prefix: String = "vis"): String?
    suspend fun saveVisionBitmap(bitmap: Bitmap, prefix: String = "vis_crop"): String?
    suspend fun decodeScaledBitmap(sourceUri: Uri, maxDimension: Int = 1024): Bitmap?
    fun createTempCameraUri(): Uri
}
