package com.demak.app.ui.screens.calibration;

import android.content.Context;
import com.demak.app.domain.contract.CalibrationManager;
import com.demak.app.domain.contract.CameraManager;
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
public final class CalibrationViewModel_Factory implements Factory<CalibrationViewModel> {
  private final Provider<Context> appContextProvider;

  private final Provider<CalibrationManager> calibrationManagerProvider;

  private final Provider<CameraManager> cameraManagerProvider;

  public CalibrationViewModel_Factory(Provider<Context> appContextProvider,
      Provider<CalibrationManager> calibrationManagerProvider,
      Provider<CameraManager> cameraManagerProvider) {
    this.appContextProvider = appContextProvider;
    this.calibrationManagerProvider = calibrationManagerProvider;
    this.cameraManagerProvider = cameraManagerProvider;
  }

  @Override
  public CalibrationViewModel get() {
    return newInstance(appContextProvider.get(), calibrationManagerProvider.get(), cameraManagerProvider.get());
  }

  public static CalibrationViewModel_Factory create(Provider<Context> appContextProvider,
      Provider<CalibrationManager> calibrationManagerProvider,
      Provider<CameraManager> cameraManagerProvider) {
    return new CalibrationViewModel_Factory(appContextProvider, calibrationManagerProvider, cameraManagerProvider);
  }

  public static CalibrationViewModel newInstance(Context appContext,
      CalibrationManager calibrationManager, CameraManager cameraManager) {
    return new CalibrationViewModel(appContext, calibrationManager, cameraManager);
  }
}
