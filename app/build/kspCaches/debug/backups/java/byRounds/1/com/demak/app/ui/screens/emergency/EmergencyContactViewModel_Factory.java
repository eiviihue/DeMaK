package com.demak.app.ui.screens.emergency;

import com.demak.app.domain.contract.ContactRepository;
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
public final class EmergencyContactViewModel_Factory implements Factory<EmergencyContactViewModel> {
  private final Provider<ContactRepository> repositoryProvider;

  public EmergencyContactViewModel_Factory(Provider<ContactRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public EmergencyContactViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static EmergencyContactViewModel_Factory create(
      Provider<ContactRepository> repositoryProvider) {
    return new EmergencyContactViewModel_Factory(repositoryProvider);
  }

  public static EmergencyContactViewModel newInstance(ContactRepository repository) {
    return new EmergencyContactViewModel(repository);
  }
}
