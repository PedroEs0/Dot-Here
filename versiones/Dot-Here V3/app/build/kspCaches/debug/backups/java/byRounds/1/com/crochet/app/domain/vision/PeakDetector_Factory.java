package com.crochet.app.domain.vision;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class PeakDetector_Factory implements Factory<PeakDetector> {
  @Override
  public PeakDetector get() {
    return newInstance();
  }

  public static PeakDetector_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static PeakDetector newInstance() {
    return new PeakDetector();
  }

  private static final class InstanceHolder {
    private static final PeakDetector_Factory INSTANCE = new PeakDetector_Factory();
  }
}
