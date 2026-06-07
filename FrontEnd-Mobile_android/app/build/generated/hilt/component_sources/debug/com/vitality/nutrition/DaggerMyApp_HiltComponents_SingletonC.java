package com.vitality.nutrition;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.vitality.nutrition.data.AuthRepository;
import com.vitality.nutrition.data.CoachRepositoryImpl;
import com.vitality.nutrition.data.NutritionRepositoryImpl;
import com.vitality.nutrition.data.RecipeRepositoryImpl;
import com.vitality.nutrition.data.UserRepositoryImpl;
import com.vitality.nutrition.di.AppModule_ProvideCalculateMacrosUseCaseFactory;
import com.vitality.nutrition.di.AppModule_ProvideCoachRepositoryFactory;
import com.vitality.nutrition.di.AppModule_ProvideGetGroceryListUseCaseFactory;
import com.vitality.nutrition.di.AppModule_ProvideGetRecipeRecommendationsUseCaseFactory;
import com.vitality.nutrition.di.AppModule_ProvideNutritionRepositoryFactory;
import com.vitality.nutrition.di.AppModule_ProvideRecipeRepositoryFactory;
import com.vitality.nutrition.di.AppModule_ProvideUserRepositoryFactory;
import com.vitality.nutrition.di.AppModule_ProvideValidateMealSafetyUseCaseFactory;
import com.vitality.nutrition.domain.CalculateMacrosUseCase;
import com.vitality.nutrition.domain.CoachRepository;
import com.vitality.nutrition.domain.GetGroceryListUseCase;
import com.vitality.nutrition.domain.GetRecipeRecommendationsUseCase;
import com.vitality.nutrition.domain.NutritionRepository;
import com.vitality.nutrition.domain.RecipeRepository;
import com.vitality.nutrition.domain.UserRepository;
import com.vitality.nutrition.domain.ValidateMealSafetyUseCase;
import com.vitality.nutrition.network.ApiService;
import com.vitality.nutrition.network.AuthInterceptor;
import com.vitality.nutrition.network.NetworkModule_ProvideApiServiceFactory;
import com.vitality.nutrition.network.NetworkModule_ProvideLoggingInterceptorFactory;
import com.vitality.nutrition.network.NetworkModule_ProvideOkHttpClientFactory;
import com.vitality.nutrition.network.NetworkModule_ProvideRetrofitFactory;
import com.vitality.nutrition.network.TokenManager;
import com.vitality.nutrition.ui.screens.CalculatorViewModel;
import com.vitality.nutrition.ui.screens.CalculatorViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.CalendarViewModel;
import com.vitality.nutrition.ui.screens.CalendarViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.CoachViewModel;
import com.vitality.nutrition.ui.screens.CoachViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.FoodSearchViewModel;
import com.vitality.nutrition.ui.screens.FoodSearchViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.GroceryViewModel;
import com.vitality.nutrition.ui.screens.GroceryViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.HomeViewModel;
import com.vitality.nutrition.ui.screens.HomeViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.LoginViewModel;
import com.vitality.nutrition.ui.screens.LoginViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.ProfileViewModel;
import com.vitality.nutrition.ui.screens.ProfileViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.ProgressViewModel;
import com.vitality.nutrition.ui.screens.ProgressViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.RecipeViewModel;
import com.vitality.nutrition.ui.screens.RecipeViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.RegisterViewModel;
import com.vitality.nutrition.ui.screens.RegisterViewModel_HiltModules;
import com.vitality.nutrition.ui.screens.WaterViewModel;
import com.vitality.nutrition.ui.screens.WaterViewModel_HiltModules;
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
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;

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
    "cast"
})
public final class DaggerMyApp_HiltComponents_SingletonC {
  private DaggerMyApp_HiltComponents_SingletonC() {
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

    public MyApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements MyApp_HiltComponents.ActivityRetainedC.Builder {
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
    public MyApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements MyApp_HiltComponents.ActivityC.Builder {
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
    public MyApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements MyApp_HiltComponents.FragmentC.Builder {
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
    public MyApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements MyApp_HiltComponents.ViewWithFragmentC.Builder {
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
    public MyApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements MyApp_HiltComponents.ViewC.Builder {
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
    public MyApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements MyApp_HiltComponents.ViewModelC.Builder {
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
    public MyApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements MyApp_HiltComponents.ServiceC.Builder {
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
    public MyApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends MyApp_HiltComponents.ViewWithFragmentC {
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

  private static final class FragmentCImpl extends MyApp_HiltComponents.FragmentC {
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

  private static final class ViewCImpl extends MyApp_HiltComponents.ViewC {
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

  private static final class ActivityCImpl extends MyApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
      injectMainActivity2(mainActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(12).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_CalculatorViewModel, CalculatorViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_CalendarViewModel, CalendarViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_CoachViewModel, CoachViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_FoodSearchViewModel, FoodSearchViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_GroceryViewModel, GroceryViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_LoginViewModel, LoginViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_ProgressViewModel, ProgressViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_RecipeViewModel, RecipeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_RegisterViewModel, RegisterViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_WaterViewModel, WaterViewModel_HiltModules.KeyModule.provide()).build());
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

    @CanIgnoreReturnValue
    private MainActivity injectMainActivity2(MainActivity instance) {
      MainActivity_MembersInjector.injectAuthRepository(instance, singletonCImpl.authRepositoryProvider.get());
      return instance;
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_vitality_nutrition_ui_screens_CalendarViewModel = "com.vitality.nutrition.ui.screens.CalendarViewModel";

      static String com_vitality_nutrition_ui_screens_RegisterViewModel = "com.vitality.nutrition.ui.screens.RegisterViewModel";

      static String com_vitality_nutrition_ui_screens_CalculatorViewModel = "com.vitality.nutrition.ui.screens.CalculatorViewModel";

      static String com_vitality_nutrition_ui_screens_HomeViewModel = "com.vitality.nutrition.ui.screens.HomeViewModel";

      static String com_vitality_nutrition_ui_screens_WaterViewModel = "com.vitality.nutrition.ui.screens.WaterViewModel";

      static String com_vitality_nutrition_ui_screens_RecipeViewModel = "com.vitality.nutrition.ui.screens.RecipeViewModel";

      static String com_vitality_nutrition_ui_screens_ProfileViewModel = "com.vitality.nutrition.ui.screens.ProfileViewModel";

      static String com_vitality_nutrition_ui_screens_LoginViewModel = "com.vitality.nutrition.ui.screens.LoginViewModel";

      static String com_vitality_nutrition_ui_screens_CoachViewModel = "com.vitality.nutrition.ui.screens.CoachViewModel";

      static String com_vitality_nutrition_ui_screens_GroceryViewModel = "com.vitality.nutrition.ui.screens.GroceryViewModel";

      static String com_vitality_nutrition_ui_screens_FoodSearchViewModel = "com.vitality.nutrition.ui.screens.FoodSearchViewModel";

      static String com_vitality_nutrition_ui_screens_ProgressViewModel = "com.vitality.nutrition.ui.screens.ProgressViewModel";

      @KeepFieldType
      CalendarViewModel com_vitality_nutrition_ui_screens_CalendarViewModel2;

      @KeepFieldType
      RegisterViewModel com_vitality_nutrition_ui_screens_RegisterViewModel2;

      @KeepFieldType
      CalculatorViewModel com_vitality_nutrition_ui_screens_CalculatorViewModel2;

      @KeepFieldType
      HomeViewModel com_vitality_nutrition_ui_screens_HomeViewModel2;

      @KeepFieldType
      WaterViewModel com_vitality_nutrition_ui_screens_WaterViewModel2;

      @KeepFieldType
      RecipeViewModel com_vitality_nutrition_ui_screens_RecipeViewModel2;

      @KeepFieldType
      ProfileViewModel com_vitality_nutrition_ui_screens_ProfileViewModel2;

      @KeepFieldType
      LoginViewModel com_vitality_nutrition_ui_screens_LoginViewModel2;

      @KeepFieldType
      CoachViewModel com_vitality_nutrition_ui_screens_CoachViewModel2;

      @KeepFieldType
      GroceryViewModel com_vitality_nutrition_ui_screens_GroceryViewModel2;

      @KeepFieldType
      FoodSearchViewModel com_vitality_nutrition_ui_screens_FoodSearchViewModel2;

      @KeepFieldType
      ProgressViewModel com_vitality_nutrition_ui_screens_ProgressViewModel2;
    }
  }

  private static final class ViewModelCImpl extends MyApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<CalculatorViewModel> calculatorViewModelProvider;

    private Provider<CalendarViewModel> calendarViewModelProvider;

    private Provider<CoachViewModel> coachViewModelProvider;

    private Provider<FoodSearchViewModel> foodSearchViewModelProvider;

    private Provider<GroceryViewModel> groceryViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<LoginViewModel> loginViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<ProgressViewModel> progressViewModelProvider;

    private Provider<RecipeViewModel> recipeViewModelProvider;

    private Provider<RegisterViewModel> registerViewModelProvider;

    private Provider<WaterViewModel> waterViewModelProvider;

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
      this.calculatorViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.calendarViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.coachViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.foodSearchViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.groceryViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.loginViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.progressViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.recipeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.registerViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.waterViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(12).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_CalculatorViewModel, ((Provider) calculatorViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_CalendarViewModel, ((Provider) calendarViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_CoachViewModel, ((Provider) coachViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_FoodSearchViewModel, ((Provider) foodSearchViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_GroceryViewModel, ((Provider) groceryViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_LoginViewModel, ((Provider) loginViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_ProgressViewModel, ((Provider) progressViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_RecipeViewModel, ((Provider) recipeViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_RegisterViewModel, ((Provider) registerViewModelProvider)).put(LazyClassKeyProvider.com_vitality_nutrition_ui_screens_WaterViewModel, ((Provider) waterViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_vitality_nutrition_ui_screens_HomeViewModel = "com.vitality.nutrition.ui.screens.HomeViewModel";

      static String com_vitality_nutrition_ui_screens_CalculatorViewModel = "com.vitality.nutrition.ui.screens.CalculatorViewModel";

      static String com_vitality_nutrition_ui_screens_ProfileViewModel = "com.vitality.nutrition.ui.screens.ProfileViewModel";

      static String com_vitality_nutrition_ui_screens_WaterViewModel = "com.vitality.nutrition.ui.screens.WaterViewModel";

      static String com_vitality_nutrition_ui_screens_ProgressViewModel = "com.vitality.nutrition.ui.screens.ProgressViewModel";

      static String com_vitality_nutrition_ui_screens_FoodSearchViewModel = "com.vitality.nutrition.ui.screens.FoodSearchViewModel";

      static String com_vitality_nutrition_ui_screens_GroceryViewModel = "com.vitality.nutrition.ui.screens.GroceryViewModel";

      static String com_vitality_nutrition_ui_screens_RecipeViewModel = "com.vitality.nutrition.ui.screens.RecipeViewModel";

      static String com_vitality_nutrition_ui_screens_CoachViewModel = "com.vitality.nutrition.ui.screens.CoachViewModel";

      static String com_vitality_nutrition_ui_screens_CalendarViewModel = "com.vitality.nutrition.ui.screens.CalendarViewModel";

      static String com_vitality_nutrition_ui_screens_RegisterViewModel = "com.vitality.nutrition.ui.screens.RegisterViewModel";

      static String com_vitality_nutrition_ui_screens_LoginViewModel = "com.vitality.nutrition.ui.screens.LoginViewModel";

      @KeepFieldType
      HomeViewModel com_vitality_nutrition_ui_screens_HomeViewModel2;

      @KeepFieldType
      CalculatorViewModel com_vitality_nutrition_ui_screens_CalculatorViewModel2;

      @KeepFieldType
      ProfileViewModel com_vitality_nutrition_ui_screens_ProfileViewModel2;

      @KeepFieldType
      WaterViewModel com_vitality_nutrition_ui_screens_WaterViewModel2;

      @KeepFieldType
      ProgressViewModel com_vitality_nutrition_ui_screens_ProgressViewModel2;

      @KeepFieldType
      FoodSearchViewModel com_vitality_nutrition_ui_screens_FoodSearchViewModel2;

      @KeepFieldType
      GroceryViewModel com_vitality_nutrition_ui_screens_GroceryViewModel2;

      @KeepFieldType
      RecipeViewModel com_vitality_nutrition_ui_screens_RecipeViewModel2;

      @KeepFieldType
      CoachViewModel com_vitality_nutrition_ui_screens_CoachViewModel2;

      @KeepFieldType
      CalendarViewModel com_vitality_nutrition_ui_screens_CalendarViewModel2;

      @KeepFieldType
      RegisterViewModel com_vitality_nutrition_ui_screens_RegisterViewModel2;

      @KeepFieldType
      LoginViewModel com_vitality_nutrition_ui_screens_LoginViewModel2;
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
          case 0: // com.vitality.nutrition.ui.screens.CalculatorViewModel 
          return (T) new CalculatorViewModel(singletonCImpl.provideUserRepositoryProvider.get(), singletonCImpl.provideCalculateMacrosUseCaseProvider.get());

          case 1: // com.vitality.nutrition.ui.screens.CalendarViewModel 
          return (T) new CalendarViewModel(singletonCImpl.provideNutritionRepositoryProvider.get());

          case 2: // com.vitality.nutrition.ui.screens.CoachViewModel 
          return (T) new CoachViewModel(singletonCImpl.provideCoachRepositoryProvider.get());

          case 3: // com.vitality.nutrition.ui.screens.FoodSearchViewModel 
          return (T) new FoodSearchViewModel(singletonCImpl.provideNutritionRepositoryProvider.get(), singletonCImpl.provideUserRepositoryProvider.get(), singletonCImpl.provideValidateMealSafetyUseCaseProvider.get(), singletonCImpl.provideApiServiceProvider.get());

          case 4: // com.vitality.nutrition.ui.screens.GroceryViewModel 
          return (T) new GroceryViewModel(singletonCImpl.provideNutritionRepositoryProvider.get(), singletonCImpl.provideGetGroceryListUseCaseProvider.get());

          case 5: // com.vitality.nutrition.ui.screens.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.provideUserRepositoryProvider.get(), singletonCImpl.provideNutritionRepositoryProvider.get(), singletonCImpl.provideCalculateMacrosUseCaseProvider.get(), singletonCImpl.provideValidateMealSafetyUseCaseProvider.get());

          case 6: // com.vitality.nutrition.ui.screens.LoginViewModel 
          return (T) new LoginViewModel(singletonCImpl.authRepositoryProvider.get());

          case 7: // com.vitality.nutrition.ui.screens.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.provideUserRepositoryProvider.get(), singletonCImpl.authRepositoryProvider.get());

          case 8: // com.vitality.nutrition.ui.screens.ProgressViewModel 
          return (T) new ProgressViewModel();

          case 9: // com.vitality.nutrition.ui.screens.RecipeViewModel 
          return (T) new RecipeViewModel(singletonCImpl.provideUserRepositoryProvider.get(), singletonCImpl.provideGetRecipeRecommendationsUseCaseProvider.get(), singletonCImpl.provideNutritionRepositoryProvider.get());

          case 10: // com.vitality.nutrition.ui.screens.RegisterViewModel 
          return (T) new RegisterViewModel(singletonCImpl.authRepositoryProvider.get());

          case 11: // com.vitality.nutrition.ui.screens.WaterViewModel 
          return (T) new WaterViewModel(singletonCImpl.provideNutritionRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends MyApp_HiltComponents.ActivityRetainedC {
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

  private static final class ServiceCImpl extends MyApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends MyApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<TokenManager> tokenManagerProvider;

    private Provider<AuthInterceptor> authInterceptorProvider;

    private Provider<HttpLoggingInterceptor> provideLoggingInterceptorProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<ApiService> provideApiServiceProvider;

    private Provider<AuthRepository> authRepositoryProvider;

    private Provider<UserRepositoryImpl> userRepositoryImplProvider;

    private Provider<UserRepository> provideUserRepositoryProvider;

    private Provider<CalculateMacrosUseCase> provideCalculateMacrosUseCaseProvider;

    private Provider<NutritionRepositoryImpl> nutritionRepositoryImplProvider;

    private Provider<NutritionRepository> provideNutritionRepositoryProvider;

    private Provider<CoachRepositoryImpl> coachRepositoryImplProvider;

    private Provider<CoachRepository> provideCoachRepositoryProvider;

    private Provider<ValidateMealSafetyUseCase> provideValidateMealSafetyUseCaseProvider;

    private Provider<GetGroceryListUseCase> provideGetGroceryListUseCaseProvider;

    private Provider<RecipeRepositoryImpl> recipeRepositoryImplProvider;

    private Provider<RecipeRepository> provideRecipeRepositoryProvider;

    private Provider<GetRecipeRecommendationsUseCase> provideGetRecipeRecommendationsUseCaseProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.tokenManagerProvider = DoubleCheck.provider(new SwitchingProvider<TokenManager>(singletonCImpl, 5));
      this.authInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<AuthInterceptor>(singletonCImpl, 4));
      this.provideLoggingInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<HttpLoggingInterceptor>(singletonCImpl, 6));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 3));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 2));
      this.provideApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<ApiService>(singletonCImpl, 1));
      this.authRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 0));
      this.userRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<UserRepositoryImpl>(singletonCImpl, 8));
      this.provideUserRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<UserRepository>(singletonCImpl, 7));
      this.provideCalculateMacrosUseCaseProvider = DoubleCheck.provider(new SwitchingProvider<CalculateMacrosUseCase>(singletonCImpl, 9));
      this.nutritionRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<NutritionRepositoryImpl>(singletonCImpl, 11));
      this.provideNutritionRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<NutritionRepository>(singletonCImpl, 10));
      this.coachRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<CoachRepositoryImpl>(singletonCImpl, 13));
      this.provideCoachRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<CoachRepository>(singletonCImpl, 12));
      this.provideValidateMealSafetyUseCaseProvider = DoubleCheck.provider(new SwitchingProvider<ValidateMealSafetyUseCase>(singletonCImpl, 14));
      this.provideGetGroceryListUseCaseProvider = DoubleCheck.provider(new SwitchingProvider<GetGroceryListUseCase>(singletonCImpl, 15));
      this.recipeRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<RecipeRepositoryImpl>(singletonCImpl, 18));
      this.provideRecipeRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<RecipeRepository>(singletonCImpl, 17));
      this.provideGetRecipeRecommendationsUseCaseProvider = DoubleCheck.provider(new SwitchingProvider<GetRecipeRecommendationsUseCase>(singletonCImpl, 16));
    }

    @Override
    public void injectMyApp(MyApp myApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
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
          case 0: // com.vitality.nutrition.data.AuthRepository 
          return (T) new AuthRepository(singletonCImpl.provideApiServiceProvider.get(), singletonCImpl.tokenManagerProvider.get());

          case 1: // com.vitality.nutrition.network.ApiService 
          return (T) NetworkModule_ProvideApiServiceFactory.provideApiService(singletonCImpl.provideRetrofitProvider.get());

          case 2: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get());

          case 3: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient(singletonCImpl.authInterceptorProvider.get(), singletonCImpl.provideLoggingInterceptorProvider.get());

          case 4: // com.vitality.nutrition.network.AuthInterceptor 
          return (T) new AuthInterceptor(singletonCImpl.tokenManagerProvider.get());

          case 5: // com.vitality.nutrition.network.TokenManager 
          return (T) new TokenManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // okhttp3.logging.HttpLoggingInterceptor 
          return (T) NetworkModule_ProvideLoggingInterceptorFactory.provideLoggingInterceptor();

          case 7: // com.vitality.nutrition.domain.UserRepository 
          return (T) AppModule_ProvideUserRepositoryFactory.provideUserRepository(singletonCImpl.userRepositoryImplProvider.get());

          case 8: // com.vitality.nutrition.data.UserRepositoryImpl 
          return (T) new UserRepositoryImpl(singletonCImpl.provideApiServiceProvider.get());

          case 9: // com.vitality.nutrition.domain.CalculateMacrosUseCase 
          return (T) AppModule_ProvideCalculateMacrosUseCaseFactory.provideCalculateMacrosUseCase();

          case 10: // com.vitality.nutrition.domain.NutritionRepository 
          return (T) AppModule_ProvideNutritionRepositoryFactory.provideNutritionRepository(singletonCImpl.nutritionRepositoryImplProvider.get());

          case 11: // com.vitality.nutrition.data.NutritionRepositoryImpl 
          return (T) new NutritionRepositoryImpl(singletonCImpl.provideApiServiceProvider.get());

          case 12: // com.vitality.nutrition.domain.CoachRepository 
          return (T) AppModule_ProvideCoachRepositoryFactory.provideCoachRepository(singletonCImpl.coachRepositoryImplProvider.get());

          case 13: // com.vitality.nutrition.data.CoachRepositoryImpl 
          return (T) new CoachRepositoryImpl();

          case 14: // com.vitality.nutrition.domain.ValidateMealSafetyUseCase 
          return (T) AppModule_ProvideValidateMealSafetyUseCaseFactory.provideValidateMealSafetyUseCase();

          case 15: // com.vitality.nutrition.domain.GetGroceryListUseCase 
          return (T) AppModule_ProvideGetGroceryListUseCaseFactory.provideGetGroceryListUseCase();

          case 16: // com.vitality.nutrition.domain.GetRecipeRecommendationsUseCase 
          return (T) AppModule_ProvideGetRecipeRecommendationsUseCaseFactory.provideGetRecipeRecommendationsUseCase(singletonCImpl.provideRecipeRepositoryProvider.get());

          case 17: // com.vitality.nutrition.domain.RecipeRepository 
          return (T) AppModule_ProvideRecipeRepositoryFactory.provideRecipeRepository(singletonCImpl.recipeRepositoryImplProvider.get());

          case 18: // com.vitality.nutrition.data.RecipeRepositoryImpl 
          return (T) new RecipeRepositoryImpl();

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
