package com.vitality.nutrition.ui.screens;

import com.vitality.nutrition.domain.CalculateMacrosUseCase;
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
public final class CalculatorViewModel_Factory implements Factory<CalculatorViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<CalculateMacrosUseCase> calculateMacrosUseCaseProvider;

  public CalculatorViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<CalculateMacrosUseCase> calculateMacrosUseCaseProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.calculateMacrosUseCaseProvider = calculateMacrosUseCaseProvider;
  }

  @Override
  public CalculatorViewModel get() {
    return newInstance(userRepositoryProvider.get(), calculateMacrosUseCaseProvider.get());
  }

  public static CalculatorViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<CalculateMacrosUseCase> calculateMacrosUseCaseProvider) {
    return new CalculatorViewModel_Factory(userRepositoryProvider, calculateMacrosUseCaseProvider);
  }

  public static CalculatorViewModel newInstance(UserRepository userRepository,
      CalculateMacrosUseCase calculateMacrosUseCase) {
    return new CalculatorViewModel(userRepository, calculateMacrosUseCase);
  }
}
