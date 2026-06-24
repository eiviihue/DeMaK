package com.demak.app.ui.screens.settings;

import com.demak.app.domain.contract.SettingsRepository;
import com.demak.app.service.locale.LocaleManager;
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
    "cast",
    "deprecation"
})
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<SettingsRepository> repositoryProvider;

  private final Provider<LocaleManager> localeManagerProvider;

  public SettingsViewModel_Factory(Provider<SettingsRepository> repositoryProvider,
      Provider<LocaleManager> localeManagerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.localeManagerProvider = localeManagerProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(repositoryProvider.get(), localeManagerProvider.get());
  }

  public static SettingsViewModel_Factory create(Provider<SettingsRepository> repositoryProvider,
      Provider<LocaleManager> localeManagerProvider) {
    return new SettingsViewModel_Factory(repositoryProvider, localeManagerProvider);
  }

  public static SettingsViewModel newInstance(SettingsRepository repository,
      LocaleManager localeManager) {
    return new SettingsViewModel(repository, localeManager);
  }
}
