package com.vitality.nutrition.ui.screens;

import com.vitality.nutrition.domain.GetRecipeRecommendationsUseCase;
import com.vitality.nutrition.domain.NutritionRepository;
import com.vitality.nutrition.domain.UserRepository;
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
public final class RecipeViewModel_Factory implements Factory<RecipeViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<GetRecipeRecommendationsUseCase> getRecipeRecommendationsUseCaseProvider;

  private final Provider<NutritionRepository> nutritionRepositoryProvider;

  public RecipeViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<GetRecipeRecommendationsUseCase> getRecipeRecommendationsUseCaseProvider,
      Provider<NutritionRepository> nutritionRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.getRecipeRecommendationsUseCaseProvider = getRecipeRecommendationsUseCaseProvider;
    this.nutritionRepositoryProvider = nutritionRepositoryProvider;
  }

  @Override
  public RecipeViewModel get() {
    return newInstance(userRepositoryProvider.get(), getRecipeRecommendationsUseCaseProvider.get(), nutritionRepositoryProvider.get());
  }

  public static RecipeViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<GetRecipeRecommendationsUseCase> getRecipeRecommendationsUseCaseProvider,
      Provider<NutritionRepository> nutritionRepositoryProvider) {
    return new RecipeViewModel_Factory(userRepositoryProvider, getRecipeRecommendationsUseCaseProvider, nutritionRepositoryProvider);
  }

  public static RecipeViewModel newInstance(UserRepository userRepository,
      GetRecipeRecommendationsUseCase getRecipeRecommendationsUseCase,
      NutritionRepository nutritionRepository) {
    return new RecipeViewModel(userRepository, getRecipeRecommendationsUseCase, nutritionRepository);
  }
}
