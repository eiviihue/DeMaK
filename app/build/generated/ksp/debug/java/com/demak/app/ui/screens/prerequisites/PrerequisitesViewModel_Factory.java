package com.demak.app.ui.screens.prerequisites;

import android.content.Context;
import com.demak.app.domain.contract.SettingsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class PrerequisitesViewModel_Factory implements Factory<PrerequisitesViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public PrerequisitesViewModel_Factory(Provider<Context> contextProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.contextProvider = contextProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public PrerequisitesViewModel get() {
    return newInstance(contextProvider.get(), settingsRepositoryProvider.get());
  }

  public static PrerequisitesViewModel_Factory create(Provider<Context> contextProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new PrerequisitesViewModel_Factory(contextProvider, settingsRepositoryProvider);
  }

  public static PrerequisitesViewModel newInstance(Context context,
      SettingsRepository settingsRepository) {
    return new PrerequisitesViewModel(context, settingsRepository);
  }
}
