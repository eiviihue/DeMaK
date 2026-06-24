package com.demak.app.detection.camera;

import android.content.Context;
import com.demak.app.detection.face.FaceMeshProcessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class CameraManagerImpl_Factory implements Factory<CameraManagerImpl> {
  private final Provider<Context> contextProvider;

  private final Provider<FaceMeshProcessor> faceMeshProcessorProvider;

  public CameraManagerImpl_Factory(Provider<Context> contextProvider,
      Provider<FaceMeshProcessor> faceMeshProcessorProvider) {
    this.contextProvider = contextProvider;
    this.faceMeshProcessorProvider = faceMeshProcessorProvider;
  }

  @Override
  public CameraManagerImpl get() {
    return newInstance(contextProvider.get(), faceMeshProcessorProvider.get());
  }

  public static CameraManagerImpl_Factory create(Provider<Context> contextProvider,
      Provider<FaceMeshProcessor> faceMeshProcessorProvider) {
    return new CameraManagerImpl_Factory(contextProvider, faceMeshProcessorProvider);
  }

  public static CameraManagerImpl newInstance(Context context,
      FaceMeshProcessor faceMeshProcessor) {
    return new CameraManagerImpl(context, faceMeshProcessor);
  }
}
