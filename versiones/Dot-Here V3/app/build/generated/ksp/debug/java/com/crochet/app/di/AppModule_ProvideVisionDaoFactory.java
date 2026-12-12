package com.crochet.app.di;

import com.crochet.app.data.local.AppDatabase;
import com.crochet.app.data.local.dao.VisionDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class AppModule_ProvideVisionDaoFactory implements Factory<VisionDao> {
  private final Provider<AppDatabase> databaseProvider;

  public AppModule_ProvideVisionDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public VisionDao get() {
    return provideVisionDao(databaseProvider.get());
  }

  public static AppModule_ProvideVisionDaoFactory create(Provider<AppDatabase> databaseProvider) {
    return new AppModule_ProvideVisionDaoFactory(databaseProvider);
  }

  public static VisionDao provideVisionDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideVisionDao(database));
  }
}
