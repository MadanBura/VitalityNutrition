package com.vitality.nutrition.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bJ\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/vitality/nutrition/ui/screens/RecipeViewModel;", "Landroidx/lifecycle/ViewModel;", "userRepository", "Lcom/vitality/nutrition/domain/UserRepository;", "getRecipeRecommendationsUseCase", "Lcom/vitality/nutrition/domain/GetRecipeRecommendationsUseCase;", "nutritionRepository", "Lcom/vitality/nutrition/domain/NutritionRepository;", "(Lcom/vitality/nutrition/domain/UserRepository;Lcom/vitality/nutrition/domain/GetRecipeRecommendationsUseCase;Lcom/vitality/nutrition/domain/NutritionRepository;)V", "_selectedFilter", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "selectedFilter", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedFilter", "()Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lcom/vitality/nutrition/ui/screens/RecipeUiState;", "getUiState", "addRecipeToCalendar", "", "recipe", "Lcom/vitality/nutrition/domain/Recipe;", "mealType", "setFilter", "filter", "app_prodDebug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class RecipeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.GetRecipeRecommendationsUseCase getRecipeRecommendationsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.NutritionRepository nutritionRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _selectedFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> selectedFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.ui.screens.RecipeUiState> uiState = null;
    
    @javax.inject.Inject()
    public RecipeViewModel(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.GetRecipeRecommendationsUseCase getRecipeRecommendationsUseCase, @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.NutritionRepository nutritionRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getSelectedFilter() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.ui.screens.RecipeUiState> getUiState() {
        return null;
    }
    
    public final void setFilter(@org.jetbrains.annotations.NotNull()
    java.lang.String filter) {
    }
    
    public final void addRecipeToCalendar(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.Recipe recipe, @org.jetbrains.annotations.NotNull()
    java.lang.String mealType) {
    }
}