package com.crochet.app.data.repository

import android.graphics.Bitmap
import android.net.Uri
import com.crochet.app.data.local.dao.VisionDao
import com.crochet.app.data.local.entity.SpectralSignatureEntity
import com.crochet.app.data.local.entity.ValidationTestEntity
import com.crochet.app.domain.repository.VisionRepository
import com.crochet.app.domain.vision.StitchAnalysisResult
import com.crochet.app.util.FileStorageHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementación del repositorio de Visión Artificial (V3) con Room SQLite y FileStorageHelper.
 */
@Singleton
class VisionRepositoryImpl @Inject constructor(
    private val visionDao: VisionDao,
    private val fileStorageHelper: FileStorageHelper
) : VisionRepository {

    private val _latestAnalysisResult = MutableStateFlow<StitchAnalysisResult?>(null)
    override val latestAnalysisResult: StateFlow<StitchAnalysisResult?> = _latestAnalysisResult.asStateFlow()

    override fun setLatestAnalysisResult(result: StitchAnalysisResult?) {
        _latestAnalysisResult.value = result
    }

    override fun getAllSpectralSignatures(): Flow<List<SpectralSignatureEntity>> {
        return visionDao.getAllSpectralSignatures()
    }

    override suspend fun getLatestSignatureByStitchType(stitchType: String): SpectralSignatureEntity? =
        withContext(Dispatchers.IO) {
            visionDao.getLatestSignatureByStitchType(stitchType)
        }

    override suspend fun saveSpectralSignature(signature: SpectralSignatureEntity): Long =
        withContext(Dispatchers.IO) {
            visionDao.insertSpectralSignature(signature)
        }

    override suspend fun updateSpectralSignature(signature: SpectralSignatureEntity) =
        withContext(Dispatchers.IO) {
            visionDao.updateSpectralSignature(signature)
        }

    override suspend fun deleteSpectralSignature(id: Long) = withContext(Dispatchers.IO) {
        visionDao.deleteSpectralSignatureById(id)
    }

    override fun getAllValidationTests(): Flow<List<ValidationTestEntity>> {
        return visionDao.getAllValidationTests()
    }

    override suspend fun saveValidationTest(test: ValidationTestEntity): Long =
        withContext(Dispatchers.IO) {
            visionDao.insertValidationTest(test)
        }

    override suspend fun deleteValidationTest(id: Long) = withContext(Dispatchers.IO) {
        visionDao.deleteValidationTestById(id)
    }

    override suspend fun clearAllValidationTests() = withContext(Dispatchers.IO) {
        visionDao.deleteAllValidationTests()
    }

    override suspend fun saveVisionImageFromUri(sourceUri: Uri, prefix: String): String? {
        return fileStorageHelper.saveVisionImageFromUri(sourceUri, prefix)
    }

    override suspend fun saveVisionBitmap(bitmap: Bitmap, prefix: String): String? {
        return fileStorageHelper.saveVisionBitmap(bitmap, prefix)
    }

    override suspend fun decodeScaledBitmap(sourceUri: Uri, maxDimension: Int): Bitmap? {
        return fileStorageHelper.decodeScaledBitmap(sourceUri, maxDimension)
    }

    override fun createTempCameraUri(): Uri {
        return fileStorageHelper.createTempCameraUri()
    }
}
