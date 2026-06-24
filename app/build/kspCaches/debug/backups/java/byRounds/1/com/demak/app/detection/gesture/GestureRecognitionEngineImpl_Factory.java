package com.demak.app.detection.gesture;

import com.demak.app.detection.face.FaceMeshProcessor;
import com.demak.app.domain.contract.SettingsRepository;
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
    "cast",
    "deprecation"
})
public final class GestureRecognitionEngineImpl_Factory implements Factory<GestureRecognitionEngineImpl> {
  private final Provider<FaceMeshProcessor> faceMeshProcessorProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public GestureRecognitionEngineImpl_Factory(Provider<FaceMeshProcessor> faceMeshProcessorProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.faceMeshProcessorProvider = faceMeshProcessorProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public GestureRecognitionEngineImpl get() {
    return newInstance(faceMeshProcessorProvider.get(), settingsRepositoryProvider.get());
  }

  public static GestureRecognitionEngineImpl_Factory create(
      Provider<FaceMeshProcessor> faceMeshProcessorProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new GestureRecognitionEngineImpl_Factory(faceMeshProcessorProvider, settingsRepositoryProvider);
  }

  public static GestureRecognitionEngineImpl newInstance(FaceMeshProcessor faceMeshProcessor,
      SettingsRepository settingsRepository) {
    return new GestureRecognitionEngineImpl(faceMeshProcessor, settingsRepository);
  }
}
