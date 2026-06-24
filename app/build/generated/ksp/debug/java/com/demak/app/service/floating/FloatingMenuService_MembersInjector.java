package com.demak.app.service.floating;

import com.demak.app.domain.contract.EmergencyCallManager;
import com.demak.app.domain.contract.FloatingMenuRepository;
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
public final class FloatingMenuService_MembersInjector implements MembersInjector<FloatingMenuService> {
  private final Provider<GestureRecognitionEngine> engineProvider;

  private final Provider<EmergencyCallManager> emergencyCallManagerProvider;

  private final Provider<FloatingMenuRepository> floatingMenuRepositoryProvider;

  public FloatingMenuService_MembersInjector(Provider<GestureRecognitionEngine> engineProvider,
      Provider<EmergencyCallManager> emergencyCallManagerProvider,
      Provider<FloatingMenuRepository> floatingMenuRepositoryProvider) {
    this.engineProvider = engineProvider;
    this.emergencyCallManagerProvider = emergencyCallManagerProvider;
    this.floatingMenuRepositoryProvider = floatingMenuRepositoryProvider;
  }

  public static MembersInjector<FloatingMenuService> create(
      Provider<GestureRecognitionEngine> engineProvider,
      Provider<EmergencyCallManager> emergencyCallManagerProvider,
      Provider<FloatingMenuRepository> floatingMenuRepositoryProvider) {
    return new FloatingMenuService_MembersInjector(engineProvider, emergencyCallManagerProvider, floatingMenuRepositoryProvider);
  }

  @Override
  public void injectMembers(FloatingMenuService instance) {
    injectEngine(instance, engineProvider.get());
    injectEmergencyCallManager(instance, emergencyCallManagerProvider.get());
    injectFloatingMenuRepository(instance, floatingMenuRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.demak.app.service.floating.FloatingMenuService.engine")
  public static void injectEngine(FloatingMenuService instance, GestureRecognitionEngine engine) {
    instance.engine = engine;
  }

  @InjectedFieldSignature("com.demak.app.service.floating.FloatingMenuService.emergencyCallManager")
  public static void injectEmergencyCallManager(FloatingMenuService instance,
      EmergencyCallManager emergencyCallManager) {
    instance.emergencyCallManager = emergencyCallManager;
  }

  @InjectedFieldSignature("com.demak.app.service.floating.FloatingMenuService.floatingMenuRepository")
  public static void injectFloatingMenuRepository(FloatingMenuService instance,
      FloatingMenuRepository floatingMenuRepository) {
    instance.floatingMenuRepository = floatingMenuRepository;
  }
}
