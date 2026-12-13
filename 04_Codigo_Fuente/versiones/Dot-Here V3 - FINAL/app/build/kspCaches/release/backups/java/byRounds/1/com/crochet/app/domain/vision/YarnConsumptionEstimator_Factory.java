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
public final class YarnConsumptionEstimator_Factory implements Factory<YarnConsumptionEstimator> {
  @Override
  public YarnConsumptionEstimator get() {
    return newInstance();
  }

  public static YarnConsumptionEstimator_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static YarnConsumptionEstimator newInstance() {
    return new YarnConsumptionEstimator();
  }

  private static final class InstanceHolder {
    private static final YarnConsumptionEstimator_Factory INSTANCE = new YarnConsumptionEstimator_Factory();
  }
}
