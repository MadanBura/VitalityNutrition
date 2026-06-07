package com.vitality.nutrition.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\u0018H\u0007\u00a8\u0006\u0019"}, d2 = {"Lcom/vitality/nutrition/di/AppModule;", "", "()V", "provideCalculateMacrosUseCase", "Lcom/vitality/nutrition/domain/CalculateMacrosUseCase;", "provideCoachRepository", "Lcom/vitality/nutrition/domain/CoachRepository;", "impl", "Lcom/vitality/nutrition/data/CoachRepositoryImpl;", "provideGetGroceryListUseCase", "Lcom/vitality/nutrition/domain/GetGroceryListUseCase;", "provideGetRecipeRecommendationsUseCase", "Lcom/vitality/nutrition/domain/GetRecipeRecommendationsUseCase;", "recipeRepository", "Lcom/vitality/nutrition/domain/RecipeRepository;", "provideNutritionRepository", "Lcom/vitality/nutrition/domain/NutritionRepository;", "Lcom/vitality/nutrition/data/NutritionRepositoryImpl;", "provideRecipeRepository", "Lcom/vitality/nutrition/data/RecipeRepositoryImpl;", "provideUserRepository", "Lcom/vitality/nutrition/domain/UserRepository;", "Lcom/vitality/nutrition/data/UserRepositoryImpl;", "provideValidateMealSafetyUseCase", "Lcom/vitality/nutrition/domain/ValidateMealSafetyUseCase;", "app_prodDebug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.vitality.nutrition.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.vitality.nutrition.domain.UserRepository provideUserRepository(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.UserRepositoryImpl impl) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.vitality.nutrition.domain.NutritionRepository provideNutritionRepository(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.NutritionRepositoryImpl impl) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.vitality.nutrition.domain.RecipeRepository provideRecipeRepository(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.RecipeRepositoryImpl impl) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.vitality.nutrition.domain.CoachRepository provideCoachRepository(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.CoachRepositoryImpl impl) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.vitality.nutrition.domain.CalculateMacrosUseCase provideCalculateMacrosUseCase() {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.vitality.nutrition.domain.ValidateMealSafetyUseCase provideValidateMealSafetyUseCase() {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.vitality.nutrition.domain.GetRecipeRecommendationsUseCase provideGetRecipeRecommendationsUseCase(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.RecipeRepository recipeRepository) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.vitality.nutrition.domain.GetGroceryListUseCase provideGetGroceryListUseCase() {
        return null;
    }
}