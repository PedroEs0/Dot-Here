package com.crochet.app.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.crochet.app.data.local.entity.SpectralSignatureEntity;
import com.crochet.app.data.local.entity.ValidationTestEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class VisionDao_Impl implements VisionDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SpectralSignatureEntity> __insertionAdapterOfSpectralSignatureEntity;

  private final EntityInsertionAdapter<ValidationTestEntity> __insertionAdapterOfValidationTestEntity;

  private final EntityDeletionOrUpdateAdapter<SpectralSignatureEntity> __deletionAdapterOfSpectralSignatureEntity;

  private final EntityDeletionOrUpdateAdapter<ValidationTestEntity> __deletionAdapterOfValidationTestEntity;

  private final EntityDeletionOrUpdateAdapter<SpectralSignatureEntity> __updateAdapterOfSpectralSignatureEntity;

  private final EntityDeletionOrUpdateAdapter<ValidationTestEntity> __updateAdapterOfValidationTestEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteSpectralSignatureById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteValidationTestById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllValidationTests;

  public VisionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSpectralSignatureEntity = new EntityInsertionAdapter<SpectralSignatureEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `spectral_signatures` (`id`,`modelName`,`stitchType`,`hookSizeMm`,`dominantFreqX`,`dominantFreqY`,`yarnMetersPerStitch`,`referenceImagePath`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SpectralSignatureEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getModelName());
        statement.bindString(3, entity.getStitchType());
        statement.bindDouble(4, entity.getHookSizeMm());
        statement.bindDouble(5, entity.getDominantFreqX());
        statement.bindDouble(6, entity.getDominantFreqY());
        statement.bindDouble(7, entity.getYarnMetersPerStitch());
        statement.bindString(8, entity.getReferenceImagePath());
        statement.bindLong(9, entity.getCreatedAt());
      }
    };
    this.__insertionAdapterOfValidationTestEntity = new EntityInsertionAdapter<ValidationTestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `validation_tests` (`id`,`sampleName`,`imagePath`,`manualStitches`,`manualRows`,`detectedStitches`,`detectedRows`,`stitchErrorPercent`,`rowErrorPercent`,`processingTimeMs`,`isWithinTolerance`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ValidationTestEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getSampleName());
        statement.bindString(3, entity.getImagePath());
        statement.bindLong(4, entity.getManualStitches());
        statement.bindLong(5, entity.getManualRows());
        statement.bindLong(6, entity.getDetectedStitches());
        statement.bindLong(7, entity.getDetectedRows());
        statement.bindDouble(8, entity.getStitchErrorPercent());
        statement.bindDouble(9, entity.getRowErrorPercent());
        statement.bindLong(10, entity.getProcessingTimeMs());
        final int _tmp = entity.isWithinTolerance() ? 1 : 0;
        statement.bindLong(11, _tmp);
        statement.bindLong(12, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfSpectralSignatureEntity = new EntityDeletionOrUpdateAdapter<SpectralSignatureEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `spectral_signatures` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SpectralSignatureEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__deletionAdapterOfValidationTestEntity = new EntityDeletionOrUpdateAdapter<ValidationTestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `validation_tests` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ValidationTestEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfSpectralSignatureEntity = new EntityDeletionOrUpdateAdapter<SpectralSignatureEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `spectral_signatures` SET `id` = ?,`modelName` = ?,`stitchType` = ?,`hookSizeMm` = ?,`dominantFreqX` = ?,`dominantFreqY` = ?,`yarnMetersPerStitch` = ?,`referenceImagePath` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SpectralSignatureEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getModelName());
        statement.bindString(3, entity.getStitchType());
        statement.bindDouble(4, entity.getHookSizeMm());
        statement.bindDouble(5, entity.getDominantFreqX());
        statement.bindDouble(6, entity.getDominantFreqY());
        statement.bindDouble(7, entity.getYarnMetersPerStitch());
        statement.bindString(8, entity.getReferenceImagePath());
        statement.bindLong(9, entity.getCreatedAt());
        statement.bindLong(10, entity.getId());
      }
    };
    this.__updateAdapterOfValidationTestEntity = new EntityDeletionOrUpdateAdapter<ValidationTestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `validation_tests` SET `id` = ?,`sampleName` = ?,`imagePath` = ?,`manualStitches` = ?,`manualRows` = ?,`detectedStitches` = ?,`detectedRows` = ?,`stitchErrorPercent` = ?,`rowErrorPercent` = ?,`processingTimeMs` = ?,`isWithinTolerance` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ValidationTestEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getSampleName());
        statement.bindString(3, entity.getImagePath());
        statement.bindLong(4, entity.getManualStitches());
        statement.bindLong(5, entity.getManualRows());
        statement.bindLong(6, entity.getDetectedStitches());
        statement.bindLong(7, entity.getDetectedRows());
        statement.bindDouble(8, entity.getStitchErrorPercent());
        statement.bindDouble(9, entity.getRowErrorPercent());
        statement.bindLong(10, entity.getProcessingTimeMs());
        final int _tmp = entity.isWithinTolerance() ? 1 : 0;
        statement.bindLong(11, _tmp);
        statement.bindLong(12, entity.getCreatedAt());
        statement.bindLong(13, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteSpectralSignatureById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM spectral_signatures WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteValidationTestById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM validation_tests WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllValidationTests = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM validation_tests";
        return _query;
      }
    };
  }

  @Override
  public Object insertSpectralSignature(final SpectralSignatureEntity signature,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfSpectralSignatureEntity.insertAndReturnId(signature);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertValidationTest(final ValidationTestEntity test,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfValidationTestEntity.insertAndReturnId(test);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteSpectralSignature(final SpectralSignatureEntity signature,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfSpectralSignatureEntity.handle(signature);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteValidationTest(final ValidationTestEntity test,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfValidationTestEntity.handle(test);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateSpectralSignature(final SpectralSignatureEntity signature,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSpectralSignatureEntity.handle(signature);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateValidationTest(final ValidationTestEntity test,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfValidationTestEntity.handle(test);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteSpectralSignatureById(final long id,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteSpectralSignatureById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteSpectralSignatureById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteValidationTestById(final long id,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteValidationTestById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteValidationTestById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAllValidationTests(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllValidationTests.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteAllValidationTests.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SpectralSignatureEntity>> getAllSpectralSignatures() {
    final String _sql = "SELECT * FROM spectral_signatures ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"spectral_signatures"}, new Callable<List<SpectralSignatureEntity>>() {
      @Override
      @NonNull
      public List<SpectralSignatureEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfModelName = CursorUtil.getColumnIndexOrThrow(_cursor, "modelName");
          final int _cursorIndexOfStitchType = CursorUtil.getColumnIndexOrThrow(_cursor, "stitchType");
          final int _cursorIndexOfHookSizeMm = CursorUtil.getColumnIndexOrThrow(_cursor, "hookSizeMm");
          final int _cursorIndexOfDominantFreqX = CursorUtil.getColumnIndexOrThrow(_cursor, "dominantFreqX");
          final int _cursorIndexOfDominantFreqY = CursorUtil.getColumnIndexOrThrow(_cursor, "dominantFreqY");
          final int _cursorIndexOfYarnMetersPerStitch = CursorUtil.getColumnIndexOrThrow(_cursor, "yarnMetersPerStitch");
          final int _cursorIndexOfReferenceImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "referenceImagePath");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<SpectralSignatureEntity> _result = new ArrayList<SpectralSignatureEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SpectralSignatureEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpModelName;
            _tmpModelName = _cursor.getString(_cursorIndexOfModelName);
            final String _tmpStitchType;
            _tmpStitchType = _cursor.getString(_cursorIndexOfStitchType);
            final double _tmpHookSizeMm;
            _tmpHookSizeMm = _cursor.getDouble(_cursorIndexOfHookSizeMm);
            final double _tmpDominantFreqX;
            _tmpDominantFreqX = _cursor.getDouble(_cursorIndexOfDominantFreqX);
            final double _tmpDominantFreqY;
            _tmpDominantFreqY = _cursor.getDouble(_cursorIndexOfDominantFreqY);
            final double _tmpYarnMetersPerStitch;
            _tmpYarnMetersPerStitch = _cursor.getDouble(_cursorIndexOfYarnMetersPerStitch);
            final String _tmpReferenceImagePath;
            _tmpReferenceImagePath = _cursor.getString(_cursorIndexOfReferenceImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new SpectralSignatureEntity(_tmpId,_tmpModelName,_tmpStitchType,_tmpHookSizeMm,_tmpDominantFreqX,_tmpDominantFreqY,_tmpYarnMetersPerStitch,_tmpReferenceImagePath,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<SpectralSignatureEntity> getSpectralSignatureById(final long id) {
    final String _sql = "SELECT * FROM spectral_signatures WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"spectral_signatures"}, new Callable<SpectralSignatureEntity>() {
      @Override
      @Nullable
      public SpectralSignatureEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfModelName = CursorUtil.getColumnIndexOrThrow(_cursor, "modelName");
          final int _cursorIndexOfStitchType = CursorUtil.getColumnIndexOrThrow(_cursor, "stitchType");
          final int _cursorIndexOfHookSizeMm = CursorUtil.getColumnIndexOrThrow(_cursor, "hookSizeMm");
          final int _cursorIndexOfDominantFreqX = CursorUtil.getColumnIndexOrThrow(_cursor, "dominantFreqX");
          final int _cursorIndexOfDominantFreqY = CursorUtil.getColumnIndexOrThrow(_cursor, "dominantFreqY");
          final int _cursorIndexOfYarnMetersPerStitch = CursorUtil.getColumnIndexOrThrow(_cursor, "yarnMetersPerStitch");
          final int _cursorIndexOfReferenceImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "referenceImagePath");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final SpectralSignatureEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpModelName;
            _tmpModelName = _cursor.getString(_cursorIndexOfModelName);
            final String _tmpStitchType;
            _tmpStitchType = _cursor.getString(_cursorIndexOfStitchType);
            final double _tmpHookSizeMm;
            _tmpHookSizeMm = _cursor.getDouble(_cursorIndexOfHookSizeMm);
            final double _tmpDominantFreqX;
            _tmpDominantFreqX = _cursor.getDouble(_cursorIndexOfDominantFreqX);
            final double _tmpDominantFreqY;
            _tmpDominantFreqY = _cursor.getDouble(_cursorIndexOfDominantFreqY);
            final double _tmpYarnMetersPerStitch;
            _tmpYarnMetersPerStitch = _cursor.getDouble(_cursorIndexOfYarnMetersPerStitch);
            final String _tmpReferenceImagePath;
            _tmpReferenceImagePath = _cursor.getString(_cursorIndexOfReferenceImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new SpectralSignatureEntity(_tmpId,_tmpModelName,_tmpStitchType,_tmpHookSizeMm,_tmpDominantFreqX,_tmpDominantFreqY,_tmpYarnMetersPerStitch,_tmpReferenceImagePath,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getLatestSignatureByStitchType(final String stitchType,
      final Continuation<? super SpectralSignatureEntity> $completion) {
    final String _sql = "SELECT * FROM spectral_signatures WHERE stitchType = ? ORDER BY createdAt DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, stitchType);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SpectralSignatureEntity>() {
      @Override
      @Nullable
      public SpectralSignatureEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfModelName = CursorUtil.getColumnIndexOrThrow(_cursor, "modelName");
          final int _cursorIndexOfStitchType = CursorUtil.getColumnIndexOrThrow(_cursor, "stitchType");
          final int _cursorIndexOfHookSizeMm = CursorUtil.getColumnIndexOrThrow(_cursor, "hookSizeMm");
          final int _cursorIndexOfDominantFreqX = CursorUtil.getColumnIndexOrThrow(_cursor, "dominantFreqX");
          final int _cursorIndexOfDominantFreqY = CursorUtil.getColumnIndexOrThrow(_cursor, "dominantFreqY");
          final int _cursorIndexOfYarnMetersPerStitch = CursorUtil.getColumnIndexOrThrow(_cursor, "yarnMetersPerStitch");
          final int _cursorIndexOfReferenceImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "referenceImagePath");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final SpectralSignatureEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpModelName;
            _tmpModelName = _cursor.getString(_cursorIndexOfModelName);
            final String _tmpStitchType;
            _tmpStitchType = _cursor.getString(_cursorIndexOfStitchType);
            final double _tmpHookSizeMm;
            _tmpHookSizeMm = _cursor.getDouble(_cursorIndexOfHookSizeMm);
            final double _tmpDominantFreqX;
            _tmpDominantFreqX = _cursor.getDouble(_cursorIndexOfDominantFreqX);
            final double _tmpDominantFreqY;
            _tmpDominantFreqY = _cursor.getDouble(_cursorIndexOfDominantFreqY);
            final double _tmpYarnMetersPerStitch;
            _tmpYarnMetersPerStitch = _cursor.getDouble(_cursorIndexOfYarnMetersPerStitch);
            final String _tmpReferenceImagePath;
            _tmpReferenceImagePath = _cursor.getString(_cursorIndexOfReferenceImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new SpectralSignatureEntity(_tmpId,_tmpModelName,_tmpStitchType,_tmpHookSizeMm,_tmpDominantFreqX,_tmpDominantFreqY,_tmpYarnMetersPerStitch,_tmpReferenceImagePath,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ValidationTestEntity>> getAllValidationTests() {
    final String _sql = "SELECT * FROM validation_tests ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"validation_tests"}, new Callable<List<ValidationTestEntity>>() {
      @Override
      @NonNull
      public List<ValidationTestEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSampleName = CursorUtil.getColumnIndexOrThrow(_cursor, "sampleName");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "imagePath");
          final int _cursorIndexOfManualStitches = CursorUtil.getColumnIndexOrThrow(_cursor, "manualStitches");
          final int _cursorIndexOfManualRows = CursorUtil.getColumnIndexOrThrow(_cursor, "manualRows");
          final int _cursorIndexOfDetectedStitches = CursorUtil.getColumnIndexOrThrow(_cursor, "detectedStitches");
          final int _cursorIndexOfDetectedRows = CursorUtil.getColumnIndexOrThrow(_cursor, "detectedRows");
          final int _cursorIndexOfStitchErrorPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "stitchErrorPercent");
          final int _cursorIndexOfRowErrorPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "rowErrorPercent");
          final int _cursorIndexOfProcessingTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "processingTimeMs");
          final int _cursorIndexOfIsWithinTolerance = CursorUtil.getColumnIndexOrThrow(_cursor, "isWithinTolerance");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ValidationTestEntity> _result = new ArrayList<ValidationTestEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ValidationTestEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSampleName;
            _tmpSampleName = _cursor.getString(_cursorIndexOfSampleName);
            final String _tmpImagePath;
            _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            final int _tmpManualStitches;
            _tmpManualStitches = _cursor.getInt(_cursorIndexOfManualStitches);
            final int _tmpManualRows;
            _tmpManualRows = _cursor.getInt(_cursorIndexOfManualRows);
            final int _tmpDetectedStitches;
            _tmpDetectedStitches = _cursor.getInt(_cursorIndexOfDetectedStitches);
            final int _tmpDetectedRows;
            _tmpDetectedRows = _cursor.getInt(_cursorIndexOfDetectedRows);
            final double _tmpStitchErrorPercent;
            _tmpStitchErrorPercent = _cursor.getDouble(_cursorIndexOfStitchErrorPercent);
            final double _tmpRowErrorPercent;
            _tmpRowErrorPercent = _cursor.getDouble(_cursorIndexOfRowErrorPercent);
            final long _tmpProcessingTimeMs;
            _tmpProcessingTimeMs = _cursor.getLong(_cursorIndexOfProcessingTimeMs);
            final boolean _tmpIsWithinTolerance;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsWithinTolerance);
            _tmpIsWithinTolerance = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ValidationTestEntity(_tmpId,_tmpSampleName,_tmpImagePath,_tmpManualStitches,_tmpManualRows,_tmpDetectedStitches,_tmpDetectedRows,_tmpStitchErrorPercent,_tmpRowErrorPercent,_tmpProcessingTimeMs,_tmpIsWithinTolerance,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<ValidationTestEntity> getValidationTestById(final long id) {
    final String _sql = "SELECT * FROM validation_tests WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"validation_tests"}, new Callable<ValidationTestEntity>() {
      @Override
      @Nullable
      public ValidationTestEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSampleName = CursorUtil.getColumnIndexOrThrow(_cursor, "sampleName");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "imagePath");
          final int _cursorIndexOfManualStitches = CursorUtil.getColumnIndexOrThrow(_cursor, "manualStitches");
          final int _cursorIndexOfManualRows = CursorUtil.getColumnIndexOrThrow(_cursor, "manualRows");
          final int _cursorIndexOfDetectedStitches = CursorUtil.getColumnIndexOrThrow(_cursor, "detectedStitches");
          final int _cursorIndexOfDetectedRows = CursorUtil.getColumnIndexOrThrow(_cursor, "detectedRows");
          final int _cursorIndexOfStitchErrorPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "stitchErrorPercent");
          final int _cursorIndexOfRowErrorPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "rowErrorPercent");
          final int _cursorIndexOfProcessingTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "processingTimeMs");
          final int _cursorIndexOfIsWithinTolerance = CursorUtil.getColumnIndexOrThrow(_cursor, "isWithinTolerance");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final ValidationTestEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSampleName;
            _tmpSampleName = _cursor.getString(_cursorIndexOfSampleName);
            final String _tmpImagePath;
            _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            final int _tmpManualStitches;
            _tmpManualStitches = _cursor.getInt(_cursorIndexOfManualStitches);
            final int _tmpManualRows;
            _tmpManualRows = _cursor.getInt(_cursorIndexOfManualRows);
            final int _tmpDetectedStitches;
            _tmpDetectedStitches = _cursor.getInt(_cursorIndexOfDetectedStitches);
            final int _tmpDetectedRows;
            _tmpDetectedRows = _cursor.getInt(_cursorIndexOfDetectedRows);
            final double _tmpStitchErrorPercent;
            _tmpStitchErrorPercent = _cursor.getDouble(_cursorIndexOfStitchErrorPercent);
            final double _tmpRowErrorPercent;
            _tmpRowErrorPercent = _cursor.getDouble(_cursorIndexOfRowErrorPercent);
            final long _tmpProcessingTimeMs;
            _tmpProcessingTimeMs = _cursor.getLong(_cursorIndexOfProcessingTimeMs);
            final boolean _tmpIsWithinTolerance;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsWithinTolerance);
            _tmpIsWithinTolerance = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new ValidationTestEntity(_tmpId,_tmpSampleName,_tmpImagePath,_tmpManualStitches,_tmpManualRows,_tmpDetectedStitches,_tmpDetectedRows,_tmpStitchErrorPercent,_tmpRowErrorPercent,_tmpProcessingTimeMs,_tmpIsWithinTolerance,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
