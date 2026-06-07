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
public final class RecipeRepositoryImpl_Factory implements Factory<RecipeRepositoryImpl> {
  @Override
  public RecipeRepositoryImpl get() {
    return newInstance();
  }

  public static RecipeRepositoryImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static RecipeRepositoryImpl newInstance() {
    return new RecipeRepositoryImpl();
  }

  private static final class InstanceHolder {
    private static final RecipeRepositoryImpl_Factory INSTANCE = new RecipeRepositoryImpl_Factory();
  }
}
