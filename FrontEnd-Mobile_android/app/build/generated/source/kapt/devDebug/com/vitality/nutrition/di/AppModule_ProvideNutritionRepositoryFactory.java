package com.vitality.nutrition.di;

import com.vitality.nutrition.data.NutritionRepositoryImpl;
import com.vitality.nutrition.domain.NutritionRepository;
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
public final class AppModule_ProvideNutritionRepositoryFactory implements Factory<NutritionRepository> {
  private final Provider<NutritionRepositoryImpl> implProvider;

  public AppModule_ProvideNutritionRepositoryFactory(
      Provider<NutritionRepositoryImpl> implProvider) {
    this.implProvider = implProvider;
  }

  @Override
  public NutritionRepository get() {
    return provideNutritionRepository(implProvider.get());
  }

  public static AppModule_ProvideNutritionRepositoryFactory create(
      Provider<NutritionRepositoryImpl> implProvider) {
    return new AppModule_ProvideNutritionRepositoryFactory(implProvider);
  }

  public static NutritionRepository provideNutritionRepository(NutritionRepositoryImpl impl) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNutritionRepository(impl));
  }
}
