package com.vitality.nutrition.di

import com.vitality.nutrition.data.*
import com.vitality.nutrition.domain.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideUserRepository(impl: UserRepositoryImpl): UserRepository = impl

    @Provides
    @Singleton
    fun provideNutritionRepository(impl: NutritionRepositoryImpl): NutritionRepository = impl

    @Provides
    @Singleton
    fun provideRecipeRepository(impl: RecipeRepositoryImpl): RecipeRepository = impl

    @Provides
    @Singleton
    fun provideCoachRepository(impl: CoachRepositoryImpl): CoachRepository = impl

    @Provides
    @Singleton
    fun provideCalculateMacrosUseCase(): CalculateMacrosUseCase {
        return CalculateMacrosUseCase()
    }

    @Provides
    @Singleton
    fun provideValidateMealSafetyUseCase(): ValidateMealSafetyUseCase {
        return ValidateMealSafetyUseCase()
    }

    @Provides
    @Singleton
    fun provideGetRecipeRecommendationsUseCase(recipeRepository: RecipeRepository): GetRecipeRecommendationsUseCase {
        return GetRecipeRecommendationsUseCase(recipeRepository)
    }

    @Provides
    @Singleton
    fun provideGetGroceryListUseCase(): GetGroceryListUseCase {
        return GetGroceryListUseCase()
    }
}
