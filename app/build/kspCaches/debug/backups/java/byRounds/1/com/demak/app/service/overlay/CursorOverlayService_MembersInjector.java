package com.demak.app.service.overlay;

import com.demak.app.domain.contract.CameraManager;
import com.demak.app.domain.contract.GestureRecognitionEngine;
import com.demak.app.domain.contract.SettingsRepository;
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
public final class CursorOverlayService_MembersInjector implements MembersInjector<CursorOverlayService> {
  private final Provider<CameraManager> cameraManagerProvider;

  private final Provider<GestureRecognitionEngine> engineProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public CursorOverlayService_MembersInjector(Provider<CameraManager> cameraManagerProvider,
      Provider<GestureRecognitionEngine> engineProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.cameraManagerProvider = cameraManagerProvider;
    this.engineProvider = engineProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  public static MembersInjector<CursorOverlayService> create(
      Provider<CameraManager> cameraManagerProvider,
      Provider<GestureRecognitionEngine> engineProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new CursorOverlayService_MembersInjector(cameraManagerProvider, engineProvider, settingsRepositoryProvider);
  }

  @Override
  public void injectMembers(CursorOverlayService instance) {
    injectCameraManager(instance, cameraManagerProvider.get());
    injectEngine(instance, engineProvider.get());
    injectSettingsRepository(instance, settingsRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.demak.app.service.overlay.CursorOverlayService.cameraManager")
  public static void injectCameraManager(CursorOverlayService instance,
      CameraManager cameraManager) {
    instance.cameraManager = cameraManager;
  }

  @InjectedFieldSignature("com.demak.app.service.overlay.CursorOverlayService.engine")
  public static void injectEngine(CursorOverlayService instance, GestureRecognitionEngine engine) {
    instance.engine = engine;
  }

  @InjectedFieldSignature("com.demak.app.service.overlay.CursorOverlayService.settingsRepository")
  public static void injectSettingsRepository(CursorOverlayService instance,
      SettingsRepository settingsRepository) {
    instance.settingsRepository = settingsRepository;
  }
}
