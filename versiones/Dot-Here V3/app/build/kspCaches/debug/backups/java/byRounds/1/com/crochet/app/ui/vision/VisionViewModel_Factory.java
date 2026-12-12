package com.crochet.app.ui.vision;

import com.crochet.app.domain.repository.ProductRepository;
import com.crochet.app.domain.repository.VisionRepository;
import com.crochet.app.domain.vision.Fft2DProcessor;
import com.crochet.app.domain.vision.ImagePreprocessor;
import com.crochet.app.domain.vision.PeakDetector;
import com.crochet.app.domain.vision.PerspectiveCorrector;
import com.crochet.app.domain.vision.YarnConsumptionEstimator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class VisionViewModel_Factory implements Factory<VisionViewModel> {
  private final Provider<VisionRepository> visionRepositoryProvider;

  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<PerspectiveCorrector> perspectiveCorrectorProvider;

  private final Provider<ImagePreprocessor> imagePreprocessorProvider;

  private final Provider<Fft2DProcessor> fft2DProcessorProvider;

  private final Provider<PeakDetector> peakDetectorProvider;

  private final Provider<YarnConsumptionEstimator> yarnConsumptionEstimatorProvider;

  public VisionViewModel_Factory(Provider<VisionRepository> visionRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<PerspectiveCorrector> perspectiveCorrectorProvider,
      Provider<ImagePreprocessor> imagePreprocessorProvider,
      Provider<Fft2DProcessor> fft2DProcessorProvider, Provider<PeakDetector> peakDetectorProvider,
      Provider<YarnConsumptionEstimator> yarnConsumptionEstimatorProvider) {
    this.visionRepositoryProvider = visionRepositoryProvider;
    this.productRepositoryProvider = productRepositoryProvider;
    this.perspectiveCorrectorProvider = perspectiveCorrectorProvider;
    this.imagePreprocessorProvider = imagePreprocessorProvider;
    this.fft2DProcessorProvider = fft2DProcessorProvider;
    this.peakDetectorProvider = peakDetectorProvider;
    this.yarnConsumptionEstimatorProvider = yarnConsumptionEstimatorProvider;
  }

  @Override
  public VisionViewModel get() {
    return newInstance(visionRepositoryProvider.get(), productRepositoryProvider.get(), perspectiveCorrectorProvider.get(), imagePreprocessorProvider.get(), fft2DProcessorProvider.get(), peakDetectorProvider.get(), yarnConsumptionEstimatorProvider.get());
  }

  public static VisionViewModel_Factory create(Provider<VisionRepository> visionRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<PerspectiveCorrector> perspectiveCorrectorProvider,
      Provider<ImagePreprocessor> imagePreprocessorProvider,
      Provider<Fft2DProcessor> fft2DProcessorProvider, Provider<PeakDetector> peakDetectorProvider,
      Provider<YarnConsumptionEstimator> yarnConsumptionEstimatorProvider) {
    return new VisionViewModel_Factory(visionRepositoryProvider, productRepositoryProvider, perspectiveCorrectorProvider, imagePreprocessorProvider, fft2DProcessorProvider, peakDetectorProvider, yarnConsumptionEstimatorProvider);
  }

  public static VisionViewModel newInstance(VisionRepository visionRepository,
      ProductRepository productRepository, PerspectiveCorrector perspectiveCorrector,
      ImagePreprocessor imagePreprocessor, Fft2DProcessor fft2DProcessor, PeakDetector peakDetector,
      YarnConsumptionEstimator yarnConsumptionEstimator) {
    return new VisionViewModel(visionRepository, productRepository, perspectiveCorrector, imagePreprocessor, fft2DProcessor, peakDetector, yarnConsumptionEstimator);
  }
}
