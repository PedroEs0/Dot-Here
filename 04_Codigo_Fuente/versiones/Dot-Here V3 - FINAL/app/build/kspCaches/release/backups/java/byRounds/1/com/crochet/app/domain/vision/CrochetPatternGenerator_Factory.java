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
public final class CrochetPatternGenerator_Factory implements Factory<CrochetPatternGenerator> {
  @Override
  public CrochetPatternGenerator get() {
    return newInstance();
  }

  public static CrochetPatternGenerator_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CrochetPatternGenerator newInstance() {
    return new CrochetPatternGenerator();
  }

  private static final class InstanceHolder {
    private static final CrochetPatternGenerator_Factory INSTANCE = new CrochetPatternGenerator_Factory();
  }
}
