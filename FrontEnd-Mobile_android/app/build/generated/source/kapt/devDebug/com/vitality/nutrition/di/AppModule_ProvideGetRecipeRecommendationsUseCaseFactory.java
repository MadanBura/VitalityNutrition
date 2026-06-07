package com.vitality.nutrition.di;

import com.vitality.nutrition.domain.GetRecipeRecommendationsUseCase;
import com.vitality.nutrition.domain.RecipeRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "cast"
})
public final class AppModule_ProvideGetRecipeRecommendationsUseCaseFactory implements Factory<GetRecipeRecommendationsUseCase> {
  private final Provider<RecipeRepository> recipeRepositoryProvider;

  public AppModule_ProvideGetRecipeRecommendationsUseCaseFactory(
      Provider<RecipeRepository> recipeRepositoryProvider) {
    this.recipeRepositoryProvider = recipeRepositoryProvider;
  }

  @Override
  public GetRecipeRecommendationsUseCase get() {
    return provideGetRecipeRecommendationsUseCase(recipeRepositoryProvider.get());
  }

  public static AppModule_ProvideGetRecipeRecommendationsUseCaseFactory create(
      Provider<RecipeRepository> recipeRepositoryProvider) {
    return new AppModule_ProvideGetRecipeRecommendationsUseCaseFactory(recipeRepositoryProvider);
  }

  public static GetRecipeRecommendationsUseCase provideGetRecipeRecommendationsUseCase(
      RecipeRepository recipeRepository) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideGetRecipeRecommendationsUseCase(recipeRepository));
  }
}
