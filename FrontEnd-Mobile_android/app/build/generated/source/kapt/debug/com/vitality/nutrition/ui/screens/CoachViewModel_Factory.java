package com.vitality.nutrition.ui.screens;

import com.vitality.nutrition.domain.CoachRepository;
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
public final class CoachViewModel_Factory implements Factory<CoachViewModel> {
  private final Provider<CoachRepository> coachRepositoryProvider;

  public CoachViewModel_Factory(Provider<CoachRepository> coachRepositoryProvider) {
    this.coachRepositoryProvider = coachRepositoryProvider;
  }

  @Override
  public CoachViewModel get() {
    return newInstance(coachRepositoryProvider.get());
  }

  public static CoachViewModel_Factory create(Provider<CoachRepository> coachRepositoryProvider) {
    return new CoachViewModel_Factory(coachRepositoryProvider);
  }

  public static CoachViewModel newInstance(CoachRepository coachRepository) {
    return new CoachViewModel(coachRepository);
  }
}
