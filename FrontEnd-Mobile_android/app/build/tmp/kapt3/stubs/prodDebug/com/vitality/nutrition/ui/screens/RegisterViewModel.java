package com.vitality.nutrition.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0012"}, d2 = {"Lcom/vitality/nutrition/ui/screens/RegisterViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/vitality/nutrition/data/AuthRepository;", "(Lcom/vitality/nutrition/data/AuthRepository;)V", "_registerState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/vitality/nutrition/network/NetworkResult;", "Lcom/vitality/nutrition/data/remote/dto/RegisterResponse;", "registerState", "Lkotlinx/coroutines/flow/StateFlow;", "getRegisterState", "()Lkotlinx/coroutines/flow/StateFlow;", "clearState", "", "register", "request", "Lcom/vitality/nutrition/data/remote/dto/RegisterRequest;", "app_prodDebug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class RegisterViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vitality.nutrition.data.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.vitality.nutrition.network.NetworkResult<com.vitality.nutrition.data.remote.dto.RegisterResponse>> _registerState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.network.NetworkResult<com.vitality.nutrition.data.remote.dto.RegisterResponse>> registerState = null;
    
    @javax.inject.Inject()
    public RegisterViewModel(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.AuthRepository authRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vitality.nutrition.network.NetworkResult<com.vitality.nutrition.data.remote.dto.RegisterResponse>> getRegisterState() {
        return null;
    }
    
    public final void register(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.remote.dto.RegisterRequest request) {
    }
    
    public final void clearState() {
    }
}