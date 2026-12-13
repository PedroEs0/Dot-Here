package com.crochet.app.di;

import com.crochet.app.data.local.dao.VisionDao;
import com.crochet.app.domain.repository.VisionRepository;
import com.crochet.app.util.FileStorageHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideVisionRepositoryFactory implements Factory<VisionRepository> {
  private final Provider<VisionDao> visionDaoProvider;

  private final Provider<FileStorageHelper> fileStorageHelperProvider;

  public AppModule_ProvideVisionRepositoryFactory(Provider<VisionDao> visionDaoProvider,
      Provider<FileStorageHelper> fileStorageHelperProvider) {
    this.visionDaoProvider = visionDaoProvider;
    this.fileStorageHelperProvider = fileStorageHelperProvider;
  }

  @Override
  public VisionRepository get() {
    return provideVisionRepository(visionDaoProvider.get(), fileStorageHelperProvider.get());
  }

  public static AppModule_ProvideVisionRepositoryFactory create(
      Provider<VisionDao> visionDaoProvider,
      Provider<FileStorageHelper> fileStorageHelperProvider) {
    return new AppModule_ProvideVisionRepositoryFactory(visionDaoProvider, fileStorageHelperProvider);
  }

  public static VisionRepository provideVisionRepository(VisionDao visionDao,
      FileStorageHelper fileStorageHelper) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideVisionRepository(visionDao, fileStorageHelper));
  }
}
