package com.demak.app.service.input;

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
public final class DeMaKInputMethodService_MembersInjector implements MembersInjector<DeMaKInputMethodService> {
  private final Provider<GestureRecognitionEngine> engineProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public DeMaKInputMethodService_MembersInjector(Provider<GestureRecognitionEngine> engineProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.engineProvider = engineProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  public static MembersInjector<DeMaKInputMethodService> create(
      Provider<GestureRecognitionEngine> engineProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new DeMaKInputMethodService_MembersInjector(engineProvider, settingsRepositoryProvider);
  }

  @Override
  public void injectMembers(DeMaKInputMethodService instance) {
    injectEngine(instance, engineProvider.get());
    injectSettingsRepository(instance, settingsRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.demak.app.service.input.DeMaKInputMethodService.engine")
  public static void injectEngine(DeMaKInputMethodService instance,
      GestureRecognitionEngine engine) {
    instance.engine = engine;
  }

  @InjectedFieldSignature("com.demak.app.service.input.DeMaKInputMethodService.settingsRepository")
  public static void injectSettingsRepository(DeMaKInputMethodService instance,
      SettingsRepository settingsRepository) {
    instance.settingsRepository = settingsRepository;
  }
}
