package com.demak.app.detection;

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
public final class CalibrationManagerImpl_Factory implements Factory<CalibrationManagerImpl> {
  private final Provider<FaceMeshProcessor> faceMeshProcessorProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public CalibrationManagerImpl_Factory(Provider<FaceMeshProcessor> faceMeshProcessorProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.faceMeshProcessorProvider = faceMeshProcessorProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public CalibrationManagerImpl get() {
    return newInstance(faceMeshProcessorProvider.get(), settingsRepositoryProvider.get());
  }

  public static CalibrationManagerImpl_Factory create(
      Provider<FaceMeshProcessor> faceMeshProcessorProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new CalibrationManagerImpl_Factory(faceMeshProcessorProvider, settingsRepositoryProvider);
  }

  public static CalibrationManagerImpl newInstance(FaceMeshProcessor faceMeshProcessor,
      SettingsRepository settingsRepository) {
    return new CalibrationManagerImpl(faceMeshProcessor, settingsRepository);
  }
}
