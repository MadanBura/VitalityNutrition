package com.vitality.nutrition.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000bR\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/vitality/nutrition/ui/screens/CalculatorViewModel;", "Landroidx/lifecycle/ViewModel;", "userRepository", "Lcom/vitality/nutrition/domain/UserRepository;", "calculateMacrosUseCase", "Lcom/vitality/nutrition/domain/CalculateMacrosUseCase;", "(Lcom/vitality/nutrition/domain/UserRepository;Lcom/vitality/nutrition/domain/CalculateMacrosUseCase;)V", "_calculatedPlan", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/vitality/nutrition/domain/MacroPlan;", "_metricsState", "Lcom/vitality/nutrition/domain/UserMetrics;", "calculatedPlan", "Lkotlinx/coroutines/flow/StateFlow;", "getCalculatedPlan", "()Lkotlinx/coroutines/flow/StateFlow;", "metricsState", "getMetricsState", "saveMetrics", "", "updateMetrics", "metrics", "app_prodDebug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CalculatorViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.CalculateMacrosUseCase calculateMacrosUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.vitality.nutrition.domain.UserMetrics> _metricsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.domain.UserMetrics> metricsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.vitality.nutrition.domain.MacroPlan> _calculatedPlan = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.domain.MacroPlan> calculatedPlan = null;
    
    @javax.inject.Inject()
    public CalculatorViewModel(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.CalculateMacrosUseCase calculateMacrosUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.domain.UserMetrics> getMetricsState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.domain.MacroPlan> getCalculatedPlan() {
        return null;
    }
    
    public final void updateMetrics(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.UserMetrics metrics) {
    }
    
    public final void saveMetrics() {
    }
}