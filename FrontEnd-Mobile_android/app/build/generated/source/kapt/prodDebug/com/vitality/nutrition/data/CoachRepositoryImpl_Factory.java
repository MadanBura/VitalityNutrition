package com.vitality.nutrition.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class CoachRepositoryImpl_Factory implements Factory<CoachRepositoryImpl> {
  @Override
  public CoachRepositoryImpl get() {
    return newInstance();
  }

  public static CoachRepositoryImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CoachRepositoryImpl newInstance() {
    return new CoachRepositoryImpl();
  }

  private static final class InstanceHolder {
    private static final CoachRepositoryImpl_Factory INSTANCE = new CoachRepositoryImpl_Factory();
  }
}
