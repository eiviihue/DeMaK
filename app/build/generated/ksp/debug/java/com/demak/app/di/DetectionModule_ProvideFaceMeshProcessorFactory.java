package com.demak.app.di;

import android.content.Context;
import com.demak.app.detection.face.FaceMeshProcessor;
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
public final class DetectionModule_ProvideFaceMeshProcessorFactory implements Factory<FaceMeshProcessor> {
  private final Provider<Context> contextProvider;

  public DetectionModule_ProvideFaceMeshProcessorFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public FaceMeshProcessor get() {
    return provideFaceMeshProcessor(contextProvider.get());
  }

  public static DetectionModule_ProvideFaceMeshProcessorFactory create(
      Provider<Context> contextProvider) {
    return new DetectionModule_ProvideFaceMeshProcessorFactory(contextProvider);
  }

  public static FaceMeshProcessor provideFaceMeshProcessor(Context context) {
    return Preconditions.checkNotNullFromProvides(DetectionModule.INSTANCE.provideFaceMeshProcessor(context));
  }
}
