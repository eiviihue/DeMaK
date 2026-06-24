package com.demak.app.di;

import android.content.Context;
import com.demak.app.detection.face.FaceMeshProcessor;
import com.demak.app.domain.contract.CameraManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class DetectionModule_ProvideCameraManagerFactory implements Factory<CameraManager> {
  private final Provider<Context> contextProvider;

  private final Provider<FaceMeshProcessor> faceMeshProcessorProvider;

  public DetectionModule_ProvideCameraManagerFactory(Provider<Context> contextProvider,
      Provider<FaceMeshProcessor> faceMeshProcessorProvider) {
    this.contextProvider = contextProvider;
    this.faceMeshProcessorProvider = faceMeshProcessorProvider;
  }

  @Override
  public CameraManager get() {
    return provideCameraManager(contextProvider.get(), faceMeshProcessorProvider.get());
  }

  public static DetectionModule_ProvideCameraManagerFactory create(
      Provider<Context> contextProvider, Provider<FaceMeshProcessor> faceMeshProcessorProvider) {
    return new DetectionModule_ProvideCameraManagerFactory(contextProvider, faceMeshProcessorProvider);
  }

  public static CameraManager provideCameraManager(Context context,
      FaceMeshProcessor faceMeshProcessor) {
    return Preconditions.checkNotNullFromProvides(DetectionModule.INSTANCE.provideCameraManager(context, faceMeshProcessor));
  }
}
