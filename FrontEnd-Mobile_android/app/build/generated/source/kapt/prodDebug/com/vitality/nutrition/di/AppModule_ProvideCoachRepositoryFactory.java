package com.vitality.nutrition.di;

import com.vitality.nutrition.data.CoachRepositoryImpl;
import com.vitality.nutrition.domain.CoachRepository;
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
public final class AppModule_ProvideCoachRepositoryFactory implements Factory<CoachRepository> {
  private final Provider<CoachRepositoryImpl> implProvider;

  public AppModule_ProvideCoachRepositoryFactory(Provider<CoachRepositoryImpl> implProvider) {
    this.implProvider = implProvider;
  }

  @Override
  public CoachRepository get() {
    return provideCoachRepository(implProvider.get());
  }

  public static AppModule_ProvideCoachRepositoryFactory create(
      Provider<CoachRepositoryImpl> implProvider) {
    return new AppModule_ProvideCoachRepositoryFactory(implProvider);
  }

  public static CoachRepository provideCoachRepository(CoachRepositoryImpl impl) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCoachRepository(impl));
  }
}
