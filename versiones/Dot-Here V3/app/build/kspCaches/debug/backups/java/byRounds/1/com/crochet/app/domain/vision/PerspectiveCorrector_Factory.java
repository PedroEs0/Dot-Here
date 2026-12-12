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
public final class PerspectiveCorrector_Factory implements Factory<PerspectiveCorrector> {
  @Override
  public PerspectiveCorrector get() {
    return newInstance();
  }

  public static PerspectiveCorrector_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static PerspectiveCorrector newInstance() {
    return new PerspectiveCorrector();
  }

  private static final class InstanceHolder {
    private static final PerspectiveCorrector_Factory INSTANCE = new PerspectiveCorrector_Factory();
  }
}
