package com.vitality.nutrition.di;

import com.vitality.nutrition.data.UserRepositoryImpl;
import com.vitality.nutrition.domain.UserRepository;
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
public final class AppModule_ProvideUserRepositoryFactory implements Factory<UserRepository> {
  private final Provider<UserRepositoryImpl> implProvider;

  public AppModule_ProvideUserRepositoryFactory(Provider<UserRepositoryImpl> implProvider) {
    this.implProvider = implProvider;
  }

  @Override
  public UserRepository get() {
    return provideUserRepository(implProvider.get());
  }

  public static AppModule_ProvideUserRepositoryFactory create(
      Provider<UserRepositoryImpl> implProvider) {
    return new AppModule_ProvideUserRepositoryFactory(implProvider);
  }

  public static UserRepository provideUserRepository(UserRepositoryImpl impl) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideUserRepository(impl));
  }
}
