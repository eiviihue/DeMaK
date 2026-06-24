package com.demak.app.ui.screens.tutorial;

import com.demak.app.domain.contract.SettingsRepository;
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
public final class TutorialViewModel_Factory implements Factory<TutorialViewModel> {
  private final Provider<SettingsRepository> repositoryProvider;

  public TutorialViewModel_Factory(Provider<SettingsRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public TutorialViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static TutorialViewModel_Factory create(Provider<SettingsRepository> repositoryProvider) {
    return new TutorialViewModel_Factory(repositoryProvider);
  }

  public static TutorialViewModel newInstance(SettingsRepository repository) {
    return new TutorialViewModel(repository);
  }
}
