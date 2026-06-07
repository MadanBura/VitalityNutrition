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
public final class CalendarViewModel_Factory implements Factory<CalendarViewModel> {
  private final Provider<NutritionRepository> nutritionRepositoryProvider;

  public CalendarViewModel_Factory(Provider<NutritionRepository> nutritionRepositoryProvider) {
    this.nutritionRepositoryProvider = nutritionRepositoryProvider;
  }

  @Override
  public CalendarViewModel get() {
    return newInstance(nutritionRepositoryProvider.get());
  }

  public static CalendarViewModel_Factory create(
      Provider<NutritionRepository> nutritionRepositoryProvider) {
    return new CalendarViewModel_Factory(nutritionRepositoryProvider);
  }

  public static CalendarViewModel newInstance(NutritionRepository nutritionRepository) {
    return new CalendarViewModel(nutritionRepository);
  }
}
