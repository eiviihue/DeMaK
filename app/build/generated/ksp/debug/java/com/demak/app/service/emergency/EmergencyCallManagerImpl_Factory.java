package com.demak.app.service.emergency;

import android.content.Context;
import com.demak.app.domain.contract.ContactRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class EmergencyCallManagerImpl_Factory implements Factory<EmergencyCallManagerImpl> {
  private final Provider<Context> contextProvider;

  private final Provider<ContactRepository> contactRepositoryProvider;

  public EmergencyCallManagerImpl_Factory(Provider<Context> contextProvider,
      Provider<ContactRepository> contactRepositoryProvider) {
    this.contextProvider = contextProvider;
    this.contactRepositoryProvider = contactRepositoryProvider;
  }

  @Override
  public EmergencyCallManagerImpl get() {
    return newInstance(contextProvider.get(), contactRepositoryProvider.get());
  }

  public static EmergencyCallManagerImpl_Factory create(Provider<Context> contextProvider,
      Provider<ContactRepository> contactRepositoryProvider) {
    return new EmergencyCallManagerImpl_Factory(contextProvider, contactRepositoryProvider);
  }

  public static EmergencyCallManagerImpl newInstance(Context context,
      ContactRepository contactRepository) {
    return new EmergencyCallManagerImpl(context, contactRepository);
  }
}
