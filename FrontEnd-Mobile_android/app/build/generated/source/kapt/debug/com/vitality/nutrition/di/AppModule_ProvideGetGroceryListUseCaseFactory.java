package com.vitality.nutrition.di;

import com.vitality.nutrition.domain.GetGroceryListUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class AppModule_ProvideGetGroceryListUseCaseFactory implements Factory<GetGroceryListUseCase> {
  @Override
  public GetGroceryListUseCase get() {
    return provideGetGroceryListUseCase();
  }

  public static AppModule_ProvideGetGroceryListUseCaseFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static GetGroceryListUseCase provideGetGroceryListUseCase() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideGetGroceryListUseCase());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideGetGroceryListUseCaseFactory INSTANCE = new AppModule_ProvideGetGroceryListUseCaseFactory();
  }
}
