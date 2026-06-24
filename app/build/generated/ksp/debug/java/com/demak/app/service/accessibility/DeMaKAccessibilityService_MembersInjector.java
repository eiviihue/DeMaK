package com.demak.app.service.accessibility;

import com.demak.app.domain.contract.GestureRecognitionEngine;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class DeMaKAccessibilityService_MembersInjector implements MembersInjector<DeMaKAccessibilityService> {
  private final Provider<GestureRecognitionEngine> engineProvider;

  public DeMaKAccessibilityService_MembersInjector(
      Provider<GestureRecognitionEngine> engineProvider) {
    this.engineProvider = engineProvider;
  }

  public static MembersInjector<DeMaKAccessibilityService> create(
      Provider<GestureRecognitionEngine> engineProvider) {
    return new DeMaKAccessibilityService_MembersInjector(engineProvider);
  }

  @Override
  public void injectMembers(DeMaKAccessibilityService instance) {
    injectEngine(instance, engineProvider.get());
  }

  @InjectedFieldSignature("com.demak.app.service.accessibility.DeMaKAccessibilityService.engine")
  public static void injectEngine(DeMaKAccessibilityService instance,
      GestureRecognitionEngine engine) {
    instance.engine = engine;
  }
}
