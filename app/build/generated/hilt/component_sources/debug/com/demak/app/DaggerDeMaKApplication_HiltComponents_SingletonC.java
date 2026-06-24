package com.demak.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.demak.app.data.repository.ContactRepositoryImpl;
import com.demak.app.data.repository.FloatingMenuRepositoryImpl;
import com.demak.app.data.repository.SettingsRepositoryImpl;
import com.demak.app.detection.CalibrationManagerImpl;
import com.demak.app.detection.face.FaceMeshProcessor;
import com.demak.app.detection.gesture.GestureRecognitionEngineImpl;
import com.demak.app.di.DataStoreModule_ProvideDataStoreFactory;
import com.demak.app.di.DetectionModule_ProvideCameraManagerFactory;
import com.demak.app.di.DetectionModule_ProvideFaceMeshProcessorFactory;
import com.demak.app.domain.contract.CameraManager;
import com.demak.app.service.accessibility.DeMaKAccessibilityService;
import com.demak.app.service.accessibility.DeMaKAccessibilityService_MembersInjector;
import com.demak.app.service.emergency.EmergencyCallManagerImpl;
import com.demak.app.service.floating.FloatingMenuService;
import com.demak.app.service.floating.FloatingMenuService_MembersInjector;
import com.demak.app.service.input.DeMaKInputMethodService;
import com.demak.app.service.input.DeMaKInputMethodService_MembersInjector;
import com.demak.app.service.locale.LocaleManager;
import com.demak.app.service.overlay.CursorOverlayService;
import com.demak.app.service.overlay.CursorOverlayService_MembersInjector;
import com.demak.app.ui.RootViewModel;
import com.demak.app.ui.RootViewModel_HiltModules;
import com.demak.app.ui.screens.calibration.CalibrationViewModel;
import com.demak.app.ui.screens.calibration.CalibrationViewModel_HiltModules;
import com.demak.app.ui.screens.emergency.EmergencyContactViewModel;
import com.demak.app.ui.screens.emergency.EmergencyContactViewModel_HiltModules;
import com.demak.app.ui.screens.floating_menu.FloatingMenuViewModel;
import com.demak.app.ui.screens.floating_menu.FloatingMenuViewModel_HiltModules;
import com.demak.app.ui.screens.prerequisites.PrerequisitesViewModel;
import com.demak.app.ui.screens.prerequisites.PrerequisitesViewModel_HiltModules;
import com.demak.app.ui.screens.settings.SettingsViewModel;
import com.demak.app.ui.screens.settings.SettingsViewModel_HiltModules;
import com.demak.app.ui.screens.tutorial.TutorialViewModel;
import com.demak.app.ui.screens.tutorial.TutorialViewModel_HiltModules;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerDeMaKApplication_HiltComponents_SingletonC {
  private DaggerDeMaKApplication_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public DeMaKApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements DeMaKApplication_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public DeMaKApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements DeMaKApplication_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public DeMaKApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements DeMaKApplication_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public DeMaKApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements DeMaKApplication_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public DeMaKApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements DeMaKApplication_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public DeMaKApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements DeMaKApplication_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public DeMaKApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements DeMaKApplication_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public DeMaKApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends DeMaKApplication_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends DeMaKApplication_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends DeMaKApplication_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends DeMaKApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity arg0) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(7).put(LazyClassKeyProvider.com_demak_app_ui_screens_calibration_CalibrationViewModel, CalibrationViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_demak_app_ui_screens_emergency_EmergencyContactViewModel, EmergencyContactViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_demak_app_ui_screens_floating_menu_FloatingMenuViewModel, FloatingMenuViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_demak_app_ui_screens_prerequisites_PrerequisitesViewModel, PrerequisitesViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_demak_app_ui_RootViewModel, RootViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_demak_app_ui_screens_settings_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_demak_app_ui_screens_tutorial_TutorialViewModel, TutorialViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_demak_app_ui_screens_calibration_CalibrationViewModel = "com.demak.app.ui.screens.calibration.CalibrationViewModel";

      static String com_demak_app_ui_screens_emergency_EmergencyContactViewModel = "com.demak.app.ui.screens.emergency.EmergencyContactViewModel";

      static String com_demak_app_ui_screens_settings_SettingsViewModel = "com.demak.app.ui.screens.settings.SettingsViewModel";

      static String com_demak_app_ui_RootViewModel = "com.demak.app.ui.RootViewModel";

      static String com_demak_app_ui_screens_tutorial_TutorialViewModel = "com.demak.app.ui.screens.tutorial.TutorialViewModel";

      static String com_demak_app_ui_screens_floating_menu_FloatingMenuViewModel = "com.demak.app.ui.screens.floating_menu.FloatingMenuViewModel";

      static String com_demak_app_ui_screens_prerequisites_PrerequisitesViewModel = "com.demak.app.ui.screens.prerequisites.PrerequisitesViewModel";

      @KeepFieldType
      CalibrationViewModel com_demak_app_ui_screens_calibration_CalibrationViewModel2;

      @KeepFieldType
      EmergencyContactViewModel com_demak_app_ui_screens_emergency_EmergencyContactViewModel2;

      @KeepFieldType
      SettingsViewModel com_demak_app_ui_screens_settings_SettingsViewModel2;

      @KeepFieldType
      RootViewModel com_demak_app_ui_RootViewModel2;

      @KeepFieldType
      TutorialViewModel com_demak_app_ui_screens_tutorial_TutorialViewModel2;

      @KeepFieldType
      FloatingMenuViewModel com_demak_app_ui_screens_floating_menu_FloatingMenuViewModel2;

      @KeepFieldType
      PrerequisitesViewModel com_demak_app_ui_screens_prerequisites_PrerequisitesViewModel2;
    }
  }

  private static final class ViewModelCImpl extends DeMaKApplication_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<CalibrationViewModel> calibrationViewModelProvider;

    private Provider<EmergencyContactViewModel> emergencyContactViewModelProvider;

    private Provider<FloatingMenuViewModel> floatingMenuViewModelProvider;

    private Provider<PrerequisitesViewModel> prerequisitesViewModelProvider;

    private Provider<RootViewModel> rootViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<TutorialViewModel> tutorialViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.calibrationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.emergencyContactViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.floatingMenuViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.prerequisitesViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.rootViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.tutorialViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(7).put(LazyClassKeyProvider.com_demak_app_ui_screens_calibration_CalibrationViewModel, ((Provider) calibrationViewModelProvider)).put(LazyClassKeyProvider.com_demak_app_ui_screens_emergency_EmergencyContactViewModel, ((Provider) emergencyContactViewModelProvider)).put(LazyClassKeyProvider.com_demak_app_ui_screens_floating_menu_FloatingMenuViewModel, ((Provider) floatingMenuViewModelProvider)).put(LazyClassKeyProvider.com_demak_app_ui_screens_prerequisites_PrerequisitesViewModel, ((Provider) prerequisitesViewModelProvider)).put(LazyClassKeyProvider.com_demak_app_ui_RootViewModel, ((Provider) rootViewModelProvider)).put(LazyClassKeyProvider.com_demak_app_ui_screens_settings_SettingsViewModel, ((Provider) settingsViewModelProvider)).put(LazyClassKeyProvider.com_demak_app_ui_screens_tutorial_TutorialViewModel, ((Provider) tutorialViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_demak_app_ui_screens_emergency_EmergencyContactViewModel = "com.demak.app.ui.screens.emergency.EmergencyContactViewModel";

      static String com_demak_app_ui_screens_prerequisites_PrerequisitesViewModel = "com.demak.app.ui.screens.prerequisites.PrerequisitesViewModel";

      static String com_demak_app_ui_screens_tutorial_TutorialViewModel = "com.demak.app.ui.screens.tutorial.TutorialViewModel";

      static String com_demak_app_ui_screens_calibration_CalibrationViewModel = "com.demak.app.ui.screens.calibration.CalibrationViewModel";

      static String com_demak_app_ui_screens_floating_menu_FloatingMenuViewModel = "com.demak.app.ui.screens.floating_menu.FloatingMenuViewModel";

      static String com_demak_app_ui_RootViewModel = "com.demak.app.ui.RootViewModel";

      static String com_demak_app_ui_screens_settings_SettingsViewModel = "com.demak.app.ui.screens.settings.SettingsViewModel";

      @KeepFieldType
      EmergencyContactViewModel com_demak_app_ui_screens_emergency_EmergencyContactViewModel2;

      @KeepFieldType
      PrerequisitesViewModel com_demak_app_ui_screens_prerequisites_PrerequisitesViewModel2;

      @KeepFieldType
      TutorialViewModel com_demak_app_ui_screens_tutorial_TutorialViewModel2;

      @KeepFieldType
      CalibrationViewModel com_demak_app_ui_screens_calibration_CalibrationViewModel2;

      @KeepFieldType
      FloatingMenuViewModel com_demak_app_ui_screens_floating_menu_FloatingMenuViewModel2;

      @KeepFieldType
      RootViewModel com_demak_app_ui_RootViewModel2;

      @KeepFieldType
      SettingsViewModel com_demak_app_ui_screens_settings_SettingsViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.demak.app.ui.screens.calibration.CalibrationViewModel 
          return (T) new CalibrationViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.calibrationManagerImplProvider.get(), singletonCImpl.provideCameraManagerProvider.get());

          case 1: // com.demak.app.ui.screens.emergency.EmergencyContactViewModel 
          return (T) new EmergencyContactViewModel(singletonCImpl.contactRepositoryImplProvider.get());

          case 2: // com.demak.app.ui.screens.floating_menu.FloatingMenuViewModel 
          return (T) new FloatingMenuViewModel(singletonCImpl.floatingMenuRepositoryImplProvider.get());

          case 3: // com.demak.app.ui.screens.prerequisites.PrerequisitesViewModel 
          return (T) new PrerequisitesViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.settingsRepositoryImplProvider.get());

          case 4: // com.demak.app.ui.RootViewModel 
          return (T) new RootViewModel(singletonCImpl.settingsRepositoryImplProvider.get());

          case 5: // com.demak.app.ui.screens.settings.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.settingsRepositoryImplProvider.get(), singletonCImpl.localeManagerProvider.get());

          case 6: // com.demak.app.ui.screens.tutorial.TutorialViewModel 
          return (T) new TutorialViewModel(singletonCImpl.settingsRepositoryImplProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends DeMaKApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends DeMaKApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }

    @Override
    public void injectDeMaKAccessibilityService(DeMaKAccessibilityService arg0) {
      injectDeMaKAccessibilityService2(arg0);
    }

    @Override
    public void injectFloatingMenuService(FloatingMenuService arg0) {
      injectFloatingMenuService2(arg0);
    }

    @Override
    public void injectDeMaKInputMethodService(DeMaKInputMethodService arg0) {
      injectDeMaKInputMethodService2(arg0);
    }

    @Override
    public void injectCursorOverlayService(CursorOverlayService arg0) {
      injectCursorOverlayService2(arg0);
    }

    @CanIgnoreReturnValue
    private DeMaKAccessibilityService injectDeMaKAccessibilityService2(
        DeMaKAccessibilityService instance) {
      DeMaKAccessibilityService_MembersInjector.injectEngine(instance, singletonCImpl.gestureRecognitionEngineImplProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private FloatingMenuService injectFloatingMenuService2(FloatingMenuService instance2) {
      FloatingMenuService_MembersInjector.injectEngine(instance2, singletonCImpl.gestureRecognitionEngineImplProvider.get());
      FloatingMenuService_MembersInjector.injectEmergencyCallManager(instance2, singletonCImpl.emergencyCallManagerImplProvider.get());
      FloatingMenuService_MembersInjector.injectFloatingMenuRepository(instance2, singletonCImpl.floatingMenuRepositoryImplProvider.get());
      return instance2;
    }

    @CanIgnoreReturnValue
    private DeMaKInputMethodService injectDeMaKInputMethodService2(
        DeMaKInputMethodService instance3) {
      DeMaKInputMethodService_MembersInjector.injectEngine(instance3, singletonCImpl.gestureRecognitionEngineImplProvider.get());
      DeMaKInputMethodService_MembersInjector.injectSettingsRepository(instance3, singletonCImpl.settingsRepositoryImplProvider.get());
      return instance3;
    }

    @CanIgnoreReturnValue
    private CursorOverlayService injectCursorOverlayService2(CursorOverlayService instance4) {
      CursorOverlayService_MembersInjector.injectCameraManager(instance4, singletonCImpl.provideCameraManagerProvider.get());
      CursorOverlayService_MembersInjector.injectEngine(instance4, singletonCImpl.gestureRecognitionEngineImplProvider.get());
      CursorOverlayService_MembersInjector.injectSettingsRepository(instance4, singletonCImpl.settingsRepositoryImplProvider.get());
      return instance4;
    }
  }

  private static final class SingletonCImpl extends DeMaKApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<FaceMeshProcessor> provideFaceMeshProcessorProvider;

    private Provider<DataStore<Preferences>> provideDataStoreProvider;

    private Provider<SettingsRepositoryImpl> settingsRepositoryImplProvider;

    private Provider<CalibrationManagerImpl> calibrationManagerImplProvider;

    private Provider<CameraManager> provideCameraManagerProvider;

    private Provider<ContactRepositoryImpl> contactRepositoryImplProvider;

    private Provider<FloatingMenuRepositoryImpl> floatingMenuRepositoryImplProvider;

    private Provider<LocaleManager> localeManagerProvider;

    private Provider<GestureRecognitionEngineImpl> gestureRecognitionEngineImplProvider;

    private Provider<EmergencyCallManagerImpl> emergencyCallManagerImplProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideFaceMeshProcessorProvider = DoubleCheck.provider(new SwitchingProvider<FaceMeshProcessor>(singletonCImpl, 1));
      this.provideDataStoreProvider = DoubleCheck.provider(new SwitchingProvider<DataStore<Preferences>>(singletonCImpl, 3));
      this.settingsRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<SettingsRepositoryImpl>(singletonCImpl, 2));
      this.calibrationManagerImplProvider = DoubleCheck.provider(new SwitchingProvider<CalibrationManagerImpl>(singletonCImpl, 0));
      this.provideCameraManagerProvider = DoubleCheck.provider(new SwitchingProvider<CameraManager>(singletonCImpl, 4));
      this.contactRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ContactRepositoryImpl>(singletonCImpl, 5));
      this.floatingMenuRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<FloatingMenuRepositoryImpl>(singletonCImpl, 6));
      this.localeManagerProvider = DoubleCheck.provider(new SwitchingProvider<LocaleManager>(singletonCImpl, 7));
      this.gestureRecognitionEngineImplProvider = DoubleCheck.provider(new SwitchingProvider<GestureRecognitionEngineImpl>(singletonCImpl, 8));
      this.emergencyCallManagerImplProvider = DoubleCheck.provider(new SwitchingProvider<EmergencyCallManagerImpl>(singletonCImpl, 9));
    }

    @Override
    public void injectDeMaKApplication(DeMaKApplication deMaKApplication) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.demak.app.detection.CalibrationManagerImpl 
          return (T) new CalibrationManagerImpl(singletonCImpl.provideFaceMeshProcessorProvider.get(), singletonCImpl.settingsRepositoryImplProvider.get());

          case 1: // com.demak.app.detection.face.FaceMeshProcessor 
          return (T) DetectionModule_ProvideFaceMeshProcessorFactory.provideFaceMeshProcessor(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.demak.app.data.repository.SettingsRepositoryImpl 
          return (T) new SettingsRepositoryImpl(singletonCImpl.provideDataStoreProvider.get());

          case 3: // androidx.datastore.core.DataStore<androidx.datastore.preferences.core.Preferences> 
          return (T) DataStoreModule_ProvideDataStoreFactory.provideDataStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.demak.app.domain.contract.CameraManager 
          return (T) DetectionModule_ProvideCameraManagerFactory.provideCameraManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideFaceMeshProcessorProvider.get());

          case 5: // com.demak.app.data.repository.ContactRepositoryImpl 
          return (T) new ContactRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideDataStoreProvider.get());

          case 6: // com.demak.app.data.repository.FloatingMenuRepositoryImpl 
          return (T) new FloatingMenuRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideDataStoreProvider.get());

          case 7: // com.demak.app.service.locale.LocaleManager 
          return (T) new LocaleManager();

          case 8: // com.demak.app.detection.gesture.GestureRecognitionEngineImpl 
          return (T) new GestureRecognitionEngineImpl(singletonCImpl.provideFaceMeshProcessorProvider.get(), singletonCImpl.settingsRepositoryImplProvider.get());

          case 9: // com.demak.app.service.emergency.EmergencyCallManagerImpl 
          return (T) new EmergencyCallManagerImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.contactRepositoryImplProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
