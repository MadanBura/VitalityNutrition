package com.vitality.nutrition.ui.screens;

import com.vitality.nutrition.domain.GetGroceryListUseCase;
import com.vitality.nutrition.domain.NutritionRepository;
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
public final class GroceryViewModel_Factory implements Factory<GroceryViewModel> {
  private final Provider<NutritionRepository> nutritionRepositoryProvider;

  private final Provider<GetGroceryListUseCase> getGroceryListUseCaseProvider;

  public GroceryViewModel_Factory(Provider<NutritionRepository> nutritionRepositoryProvider,
      Provider<GetGroceryListUseCase> getGroceryListUseCaseProvider) {
    this.nutritionRepositoryProvider = nutritionRepositoryProvider;
    this.getGroceryListUseCaseProvider = getGroceryListUseCaseProvider;
  }

  @Override
  public GroceryViewModel get() {
    return newInstance(nutritionRepositoryProvider.get(), getGroceryListUseCaseProvider.get());
  }

  public static GroceryViewModel_Factory create(
      Provider<NutritionRepository> nutritionRepositoryProvider,
      Provider<GetGroceryListUseCase> getGroceryListUseCaseProvider) {
    return new GroceryViewModel_Factory(nutritionRepositoryProvider, getGroceryListUseCaseProvider);
  }

  public static GroceryViewModel newInstance(NutritionRepository nutritionRepository,
      GetGroceryListUseCase getGroceryListUseCase) {
    return new GroceryViewModel(nutritionRepository, getGroceryListUseCase);
  }
}
