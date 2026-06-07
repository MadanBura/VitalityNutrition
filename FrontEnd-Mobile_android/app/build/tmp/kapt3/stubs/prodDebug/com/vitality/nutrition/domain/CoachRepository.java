package com.vitality.nutrition.domain;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u0010"}, d2 = {"Lcom/vitality/nutrition/domain/CoachRepository;", "", "addCoachNote", "", "note", "Lcom/vitality/nutrition/domain/CoachNote;", "(Lcom/vitality/nutrition/domain/CoachNote;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCoachPortalState", "Lkotlinx/coroutines/flow/Flow;", "Lcom/vitality/nutrition/domain/CoachPortalState;", "updateConnectionStatus", "isConnected", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWritePermission", "hasPermission", "app_prodDebug"})
public abstract interface CoachRepository {
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.vitality.nutrition.domain.CoachPortalState> getCoachPortalState();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateConnectionStatus(boolean isConnected, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateWritePermission(boolean hasPermission, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addCoachNote(@org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.domain.CoachNote note, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}