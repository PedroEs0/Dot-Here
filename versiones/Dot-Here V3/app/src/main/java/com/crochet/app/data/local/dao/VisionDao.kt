package com.crochet.app.data.local.dao

import androidx.room.*
import com.crochet.app.data.local.entity.SpectralSignatureEntity
import com.crochet.app.data.local.entity.ValidationTestEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) para el módulo de Visión Artificial (V3):
 * gestión de firmas espectrales calibradas y pruebas de validación estadística.
 */
@Dao
interface VisionDao {

    // ==========================================
    // FIRMAS ESPECTRALES (CALIBRACIÓN)
    // ==========================================

    @Query("SELECT * FROM spectral_signatures ORDER BY createdAt DESC")
    fun getAllSpectralSignatures(): Flow<List<SpectralSignatureEntity>>

    @Query("SELECT * FROM spectral_signatures WHERE id = :id LIMIT 1")
    fun getSpectralSignatureById(id: Long): Flow<SpectralSignatureEntity?>

    @Query("SELECT * FROM spectral_signatures WHERE stitchType = :stitchType ORDER BY createdAt DESC LIMIT 1")
    suspend fun getLatestSignatureByStitchType(stitchType: String): SpectralSignatureEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSpectralSignature(signature: SpectralSignatureEntity): Long

    @Update
    suspend fun updateSpectralSignature(signature: SpectralSignatureEntity)

    @Delete
    suspend fun deleteSpectralSignature(signature: SpectralSignatureEntity)

    @Query("DELETE FROM spectral_signatures WHERE id = :id")
    suspend fun deleteSpectralSignatureById(id: Long)

    // ==========================================
    // PRUEBAS DE VALIDACIÓN ESTADÍSTICA
    // ==========================================

    @Query("SELECT * FROM validation_tests ORDER BY createdAt DESC")
    fun getAllValidationTests(): Flow<List<ValidationTestEntity>>

    @Query("SELECT * FROM validation_tests WHERE id = :id LIMIT 1")
    fun getValidationTestById(id: Long): Flow<ValidationTestEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertValidationTest(test: ValidationTestEntity): Long

    @Update
    suspend fun updateValidationTest(test: ValidationTestEntity)

    @Delete
    suspend fun deleteValidationTest(test: ValidationTestEntity)

    @Query("DELETE FROM validation_tests WHERE id = :id")
    suspend fun deleteValidationTestById(id: Long)

    @Query("DELETE FROM validation_tests")
    suspend fun deleteAllValidationTests()
}
