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
public final class Fft2DProcessor_Factory implements Factory<Fft2DProcessor> {
  @Override
  public Fft2DProcessor get() {
    return newInstance();
  }

  public static Fft2DProcessor_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static Fft2DProcessor newInstance() {
    return new Fft2DProcessor();
  }

  private static final class InstanceHolder {
    private static final Fft2DProcessor_Factory INSTANCE = new Fft2DProcessor_Factory();
  }
}
