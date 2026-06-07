package com.vitality.nutrition.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0013"}, d2 = {"Lcom/vitality/nutrition/ui/screens/CoachViewModel;", "Landroidx/lifecycle/ViewModel;", "coachRepository", "Lcom/vitality/nutrition/domain/CoachRepository;", "(Lcom/vitality/nutrition/domain/CoachRepository;)V", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/vitality/nutrition/domain/CoachPortalState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "sendMessage", "", "messageText", "", "toggleConnection", "isConnected", "", "togglePermissions", "hasPermission", "app_prodDebug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CoachViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.domain.CoachRepository coachRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.domain.CoachPortalState> uiState = null;
    
    @javax.inject.Inject()
    public CoachViewModel(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.CoachRepository coachRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.domain.CoachPortalState> getUiState() {
        return null;
    }
    
    public final void toggleConnection(boolean isConnected) {
    }
    
    public final void togglePermissions(boolean hasPermission) {
    }
    
    public final void sendMessage(@org.jetbrains.annotations.NotNull()
    java.lang.String messageText) {
    }
}