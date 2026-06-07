package com.vitality.nutrition.data;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0016J\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/vitality/nutrition/data/CoachRepositoryImpl;", "Lcom/vitality/nutrition/domain/CoachRepository;", "()V", "coachState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/vitality/nutrition/domain/CoachPortalState;", "addCoachNote", "", "note", "Lcom/vitality/nutrition/domain/CoachNote;", "(Lcom/vitality/nutrition/domain/CoachNote;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCoachPortalState", "Lkotlinx/coroutines/flow/Flow;", "updateConnectionStatus", "isConnected", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWritePermission", "hasPermission", "app_prodDebug"})
public final class CoachRepositoryImpl implements com.vitality.nutrition.domain.CoachRepository {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.vitality.nutrition.domain.CoachPortalState> coachState = null;
    
    @javax.inject.Inject()
    public CoachRepositoryImpl() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.vitality.nutrition.domain.CoachPortalState> getCoachPortalState() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object updateConnectionStatus(boolean isConnected, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object updateWritePermission(boolean hasPermission, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object addCoachNote(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.CoachNote note, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}