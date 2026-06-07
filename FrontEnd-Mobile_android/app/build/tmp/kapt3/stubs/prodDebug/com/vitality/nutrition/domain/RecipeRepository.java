package com.vitality.nutrition.domain;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u00a6@\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/vitality/nutrition/domain/RecipeRepository;", "", "addRecipe", "", "recipe", "Lcom/vitality/nutrition/domain/Recipe;", "(Lcom/vitality/nutrition/domain/Recipe;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecipes", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodDebug"})
public abstract interface RecipeRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRecipes(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.vitality.nutrition.domain.Recipe>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addRecipe(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.Recipe recipe, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}