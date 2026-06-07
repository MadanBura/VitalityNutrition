package com.vitality.nutrition.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J8\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/vitality/nutrition/ui/screens/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "userRepository", "Lcom/vitality/nutrition/domain/UserRepository;", "nutritionRepository", "Lcom/vitality/nutrition/domain/NutritionRepository;", "calculateMacrosUseCase", "Lcom/vitality/nutrition/domain/CalculateMacrosUseCase;", "validateMealSafetyUseCase", "Lcom/vitality/nutrition/domain/ValidateMealSafetyUseCase;", "(Lcom/vitality/nutrition/domain/UserRepository;Lcom/vitality/nutrition/domain/NutritionRepository;Lcom/vitality/nutrition/domain/CalculateMacrosUseCase;Lcom/vitality/nutrition/domain/ValidateMealSafetyUseCase;)V", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/vitality/nutrition/ui/screens/HomeUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "deleteLoggedMeal", "", "mealId", "", "logMealDirectly", "title", "calories", "", "proteinGrams", "carbGrams", "fatGrams", "mealType", "app_prodDebug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class HomeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.NutritionRepository nutritionRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.CalculateMacrosUseCase calculateMacrosUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.ValidateMealSafetyUseCase validateMealSafetyUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.ui.screens.HomeUiState> uiState = null;
    
    @javax.inject.Inject()
    public HomeViewModel(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.NutritionRepository nutritionRepository, @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.CalculateMacrosUseCase calculateMacrosUseCase, @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.ValidateMealSafetyUseCase validateMealSafetyUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.ui.screens.HomeUiState> getUiState() {
        return null;
    }
    
    public final void deleteLoggedMeal(@org.jetbrains.annotations.NotNull()
    java.lang.String mealId) {
    }
    
    public final void logMealDirectly(@org.jetbrains.annotations.NotNull()
    java.lang.String title, int calories, int proteinGrams, int carbGrams, int fatGrams, @org.jetbrains.annotations.NotNull()
    java.lang.String mealType) {
    }
}