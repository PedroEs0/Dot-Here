package com.crochet.app.data.repository;

import com.crochet.app.data.local.dao.VisionDao;
import com.crochet.app.util.FileStorageHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class VisionRepositoryImpl_Factory implements Factory<VisionRepositoryImpl> {
  private final Provider<VisionDao> visionDaoProvider;

  private final Provider<FileStorageHelper> fileStorageHelperProvider;

  public VisionRepositoryImpl_Factory(Provider<VisionDao> visionDaoProvider,
      Provider<FileStorageHelper> fileStorageHelperProvider) {
    this.visionDaoProvider = visionDaoProvider;
    this.fileStorageHelperProvider = fileStorageHelperProvider;
  }

  @Override
  public VisionRepositoryImpl get() {
    return newInstance(visionDaoProvider.get(), fileStorageHelperProvider.get());
  }

  public static VisionRepositoryImpl_Factory create(Provider<VisionDao> visionDaoProvider,
      Provider<FileStorageHelper> fileStorageHelperProvider) {
    return new VisionRepositoryImpl_Factory(visionDaoProvider, fileStorageHelperProvider);
  }

  public static VisionRepositoryImpl newInstance(VisionDao visionDao,
      FileStorageHelper fileStorageHelper) {
    return new VisionRepositoryImpl(visionDao, fileStorageHelper);
  }
}
