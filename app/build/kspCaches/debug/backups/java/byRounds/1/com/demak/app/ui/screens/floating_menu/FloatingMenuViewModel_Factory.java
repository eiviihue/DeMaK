package com.demak.app.ui.screens.floating_menu;

import com.demak.app.domain.contract.FloatingMenuRepository;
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
public final class FloatingMenuViewModel_Factory implements Factory<FloatingMenuViewModel> {
  private final Provider<FloatingMenuRepository> repositoryProvider;

  public FloatingMenuViewModel_Factory(Provider<FloatingMenuRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public FloatingMenuViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static FloatingMenuViewModel_Factory create(
      Provider<FloatingMenuRepository> repositoryProvider) {
    return new FloatingMenuViewModel_Factory(repositoryProvider);
  }

  public static FloatingMenuViewModel newInstance(FloatingMenuRepository repository) {
    return new FloatingMenuViewModel(repository);
  }
}
