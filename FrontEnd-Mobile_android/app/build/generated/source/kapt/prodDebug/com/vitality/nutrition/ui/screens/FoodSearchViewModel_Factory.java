package com.vitality.nutrition.ui.screens;

import com.vitality.nutrition.domain.NutritionRepository;
import com.vitality.nutrition.domain.UserRepository;
import com.vitality.nutrition.domain.ValidateMealSafetyUseCase;
import com.vitality.nutrition.network.ApiService;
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
    "cast"
})
public final class FoodSearchViewModel_Factory implements Factory<FoodSearchViewModel> {
  private final Provider<NutritionRepository> nutritionRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<ValidateMealSafetyUseCase> validateMealSafetyUseCaseProvider;

  private final Provider<ApiService> apiServiceProvider;

  public FoodSearchViewModel_Factory(Provider<NutritionRepository> nutritionRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<ValidateMealSafetyUseCase> validateMealSafetyUseCaseProvider,
      Provider<ApiService> apiServiceProvider) {
    this.nutritionRepositoryProvider = nutritionRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.validateMealSafetyUseCaseProvider = validateMealSafetyUseCaseProvider;
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public FoodSearchViewModel get() {
    return newInstance(nutritionRepositoryProvider.get(), userRepositoryProvider.get(), validateMealSafetyUseCaseProvider.get(), apiServiceProvider.get());
  }

  public static FoodSearchViewModel_Factory create(
      Provider<NutritionRepository> nutritionRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<ValidateMealSafetyUseCase> validateMealSafetyUseCaseProvider,
      Provider<ApiService> apiServiceProvider) {
    return new FoodSearchViewModel_Factory(nutritionRepositoryProvider, userRepositoryProvider, validateMealSafetyUseCaseProvider, apiServiceProvider);
  }

  public static FoodSearchViewModel newInstance(NutritionRepository nutritionRepository,
      UserRepository userRepository, ValidateMealSafetyUseCase validateMealSafetyUseCase,
      ApiService apiService) {
    return new FoodSearchViewModel(nutritionRepository, userRepository, validateMealSafetyUseCase, apiService);
  }
}
