package com.vitality.nutrition.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/vitality/nutrition/ui/screens/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "userRepository", "Lcom/vitality/nutrition/domain/UserRepository;", "authRepository", "Lcom/vitality/nutrition/data/AuthRepository;", "(Lcom/vitality/nutrition/domain/UserRepository;Lcom/vitality/nutrition/data/AuthRepository;)V", "userMetrics", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/vitality/nutrition/domain/UserMetrics;", "getUserMetrics", "()Lkotlinx/coroutines/flow/StateFlow;", "logout", "", "onComplete", "Lkotlin/Function0;", "saveMetrics", "metrics", "app_prodDebug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProfileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.data.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.domain.UserMetrics> userMetrics = null;
    
    @javax.inject.Inject()
    public ProfileViewModel(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.AuthRepository authRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.domain.UserMetrics> getUserMetrics() {
        return null;
    }
    
    public final void saveMetrics(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.UserMetrics metrics) {
    }
    
    public final void logout(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onComplete) {
    }
}