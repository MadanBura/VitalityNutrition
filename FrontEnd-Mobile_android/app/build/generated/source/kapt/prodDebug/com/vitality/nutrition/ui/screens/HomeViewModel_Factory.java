package com.vitality.nutrition.ui.screens;

import com.vitality.nutrition.domain.CalculateMacrosUseCase;
import com.vitality.nutrition.domain.NutritionRepository;
import com.vitality.nutrition.domain.UserRepository;
import com.vitality.nutrition.domain.ValidateMealSafetyUseCase;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<NutritionRepository> nutritionRepositoryProvider;

  private final Provider<CalculateMacrosUseCase> calculateMacrosUseCaseProvider;

  private final Provider<ValidateMealSafetyUseCase> validateMealSafetyUseCaseProvider;

  public HomeViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<NutritionRepository> nutritionRepositoryProvider,
      Provider<CalculateMacrosUseCase> calculateMacrosUseCaseProvider,
      Provider<ValidateMealSafetyUseCase> validateMealSafetyUseCaseProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.nutritionRepositoryProvider = nutritionRepositoryProvider;
    this.calculateMacrosUseCaseProvider = calculateMacrosUseCaseProvider;
    this.validateMealSafetyUseCaseProvider = validateMealSafetyUseCaseProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(userRepositoryProvider.get(), nutritionRepositoryProvider.get(), calculateMacrosUseCaseProvider.get(), validateMealSafetyUseCaseProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<NutritionRepository> nutritionRepositoryProvider,
      Provider<CalculateMacrosUseCase> calculateMacrosUseCaseProvider,
      Provider<ValidateMealSafetyUseCase> validateMealSafetyUseCaseProvider) {
    return new HomeViewModel_Factory(userRepositoryProvider, nutritionRepositoryProvider, calculateMacrosUseCaseProvider, validateMealSafetyUseCaseProvider);
  }

  public static HomeViewModel newInstance(UserRepository userRepository,
      NutritionRepository nutritionRepository, CalculateMacrosUseCase calculateMacrosUseCase,
      ValidateMealSafetyUseCase validateMealSafetyUseCase) {
    return new HomeViewModel(userRepository, nutritionRepository, calculateMacrosUseCase, validateMealSafetyUseCase);
  }
}
