package com.vitality.nutrition.di;

import com.vitality.nutrition.data.RecipeRepositoryImpl;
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
public final class AppModule_ProvideRecipeRepositoryFactory implements Factory<RecipeRepository> {
  private final Provider<RecipeRepositoryImpl> implProvider;

  public AppModule_ProvideRecipeRepositoryFactory(Provider<RecipeRepositoryImpl> implProvider) {
    this.implProvider = implProvider;
  }

  @Override
  public RecipeRepository get() {
    return provideRecipeRepository(implProvider.get());
  }

  public static AppModule_ProvideRecipeRepositoryFactory create(
      Provider<RecipeRepositoryImpl> implProvider) {
    return new AppModule_ProvideRecipeRepositoryFactory(implProvider);
  }

  public static RecipeRepository provideRecipeRepository(RecipeRepositoryImpl impl) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideRecipeRepository(impl));
  }
}
