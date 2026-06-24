package com.demak.app.service.locale;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class LocaleManager_Factory implements Factory<LocaleManager> {
  @Override
  public LocaleManager get() {
    return newInstance();
  }

  public static LocaleManager_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static LocaleManager newInstance() {
    return new LocaleManager();
  }

  private static final class InstanceHolder {
    private static final LocaleManager_Factory INSTANCE = new LocaleManager_Factory();
  }
}
