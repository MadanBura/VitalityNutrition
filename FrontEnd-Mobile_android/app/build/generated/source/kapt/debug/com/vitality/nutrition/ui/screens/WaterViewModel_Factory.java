package com.vitality.nutrition.ui.screens;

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
public final class WaterViewModel_Factory implements Factory<WaterViewModel> {
  private final Provider<NutritionRepository> nutritionRepositoryProvider;

  public WaterViewModel_Factory(Provider<NutritionRepository> nutritionRepositoryProvider) {
    this.nutritionRepositoryProvider = nutritionRepositoryProvider;
  }

  @Override
  public WaterViewModel get() {
    return newInstance(nutritionRepositoryProvider.get());
  }

  public static WaterViewModel_Factory create(
      Provider<NutritionRepository> nutritionRepositoryProvider) {
    return new WaterViewModel_Factory(nutritionRepositoryProvider);
  }

  public static WaterViewModel newInstance(NutritionRepository nutritionRepository) {
    return new WaterViewModel(nutritionRepository);
  }
}
