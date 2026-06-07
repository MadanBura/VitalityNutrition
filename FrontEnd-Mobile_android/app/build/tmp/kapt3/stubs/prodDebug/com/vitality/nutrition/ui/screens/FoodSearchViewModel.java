package com.vitality.nutrition.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013J,\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u001cJ\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001aJ\u0006\u0010\u001f\u001a\u00020\u0013R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/vitality/nutrition/ui/screens/FoodSearchViewModel;", "Landroidx/lifecycle/ViewModel;", "nutritionRepository", "Lcom/vitality/nutrition/domain/NutritionRepository;", "userRepository", "Lcom/vitality/nutrition/domain/UserRepository;", "validateMealSafetyUseCase", "Lcom/vitality/nutrition/domain/ValidateMealSafetyUseCase;", "apiService", "Lcom/vitality/nutrition/network/ApiService;", "(Lcom/vitality/nutrition/domain/NutritionRepository;Lcom/vitality/nutrition/domain/UserRepository;Lcom/vitality/nutrition/domain/ValidateMealSafetyUseCase;Lcom/vitality/nutrition/network/ApiService;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/vitality/nutrition/ui/screens/FoodSearchUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "dismissAlerts", "", "logSearchedMeal", "meal", "Lcom/vitality/nutrition/domain/Meal;", "grams", "", "mealType", "", "onLogged", "Lkotlin/Function0;", "searchFood", "query", "startBarcodeScan", "app_prodDebug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class FoodSearchViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.NutritionRepository nutritionRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.ValidateMealSafetyUseCase validateMealSafetyUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.network.ApiService apiService = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.vitality.nutrition.ui.screens.FoodSearchUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.ui.screens.FoodSearchUiState> uiState = null;
    
    @javax.inject.Inject()
    public FoodSearchViewModel(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.NutritionRepository nutritionRepository, @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.ValidateMealSafetyUseCase validateMealSafetyUseCase, @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.network.ApiService apiService) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.ui.screens.FoodSearchUiState> getUiState() {
        return null;
    }
    
    public final void searchFood(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
    
    public final void startBarcodeScan() {
    }
    
    public final void logSearchedMeal(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.Meal meal, float grams, @org.jetbrains.annotations.NotNull()
    java.lang.String mealType, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLogged) {
    }
    
    public final void dismissAlerts() {
    }
}