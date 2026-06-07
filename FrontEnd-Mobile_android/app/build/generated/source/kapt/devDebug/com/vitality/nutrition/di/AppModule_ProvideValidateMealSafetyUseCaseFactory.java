package com.vitality.nutrition.di;

import com.vitality.nutrition.domain.ValidateMealSafetyUseCase;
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
public final class AppModule_ProvideValidateMealSafetyUseCaseFactory implements Factory<ValidateMealSafetyUseCase> {
  @Override
  public ValidateMealSafetyUseCase get() {
    return provideValidateMealSafetyUseCase();
  }

  public static AppModule_ProvideValidateMealSafetyUseCaseFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ValidateMealSafetyUseCase provideValidateMealSafetyUseCase() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideValidateMealSafetyUseCase());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideValidateMealSafetyUseCaseFactory INSTANCE = new AppModule_ProvideValidateMealSafetyUseCaseFactory();
  }
}
