package com.vitality.nutrition.di;

import com.vitality.nutrition.domain.CalculateMacrosUseCase;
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
public final class AppModule_ProvideCalculateMacrosUseCaseFactory implements Factory<CalculateMacrosUseCase> {
  @Override
  public CalculateMacrosUseCase get() {
    return provideCalculateMacrosUseCase();
  }

  public static AppModule_ProvideCalculateMacrosUseCaseFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CalculateMacrosUseCase provideCalculateMacrosUseCase() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCalculateMacrosUseCase());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideCalculateMacrosUseCaseFactory INSTANCE = new AppModule_ProvideCalculateMacrosUseCaseFactory();
  }
}
