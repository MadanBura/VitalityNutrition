package com.vitality.nutrition.network;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\u000f\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000e2\b\b\u0001\u0010\u0013\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\b\b\u0001\u0010\u0017\u001a\u00020\u0018H\u00a7@\u00a2\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0017\u001a\u00020\u001cH\u00a7@\u00a2\u0006\u0002\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u001f2\b\b\u0001\u0010 \u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\r2\b\b\u0001\u0010\"\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\"\u0010#\u001a\u00020\u000e2\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0013\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010$J\u0018\u0010%\u001a\u00020&2\b\b\u0001\u0010\'\u001a\u00020&H\u00a7@\u00a2\u0006\u0002\u0010(\u00a8\u0006)"}, d2 = {"Lcom/vitality/nutrition/network/ApiService;", "", "deleteMeal", "", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCalorieSummary", "Lcom/vitality/nutrition/data/remote/dto/CalorieSummaryDto;", "date", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMeals", "", "Lcom/vitality/nutrition/data/remote/dto/MealLogDto;", "getProfile", "Lcom/vitality/nutrition/data/remote/dto/UserDto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logMeal", "dto", "(Lcom/vitality/nutrition/data/remote/dto/MealLogDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/vitality/nutrition/data/remote/dto/LoginResponse;", "request", "Lcom/vitality/nutrition/data/remote/dto/LoginRequest;", "(Lcom/vitality/nutrition/data/remote/dto/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "Lcom/vitality/nutrition/data/remote/dto/RegisterResponse;", "Lcom/vitality/nutrition/data/remote/dto/RegisterRequest;", "(Lcom/vitality/nutrition/data/remote/dto/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scanBarcode", "Lcom/vitality/nutrition/data/remote/dto/FoodItemDto;", "barcode", "searchFood", "query", "updateMeal", "(JLcom/vitality/nutrition/data/remote/dto/MealLogDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMetrics", "Lcom/vitality/nutrition/data/remote/dto/UserMetricsDto;", "metrics", "(Lcom/vitality/nutrition/data/remote/dto/UserMetricsDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodDebug"})
public abstract interface ApiService {
    
    @retrofit2.http.POST(value = "api/auth/register")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object register(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.remote.dto.RegisterRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.vitality.nutrition.data.remote.dto.RegisterResponse> $completion);
    
    @retrofit2.http.POST(value = "api/auth/login")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.remote.dto.LoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.vitality.nutrition.data.remote.dto.LoginResponse> $completion);
    
    @retrofit2.http.GET(value = "api/auth/profile")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.vitality.nutrition.data.remote.dto.UserDto> $completion);
    
    @retrofit2.http.PUT(value = "api/auth/metrics")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateMetrics(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.remote.dto.UserMetricsDto metrics, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.vitality.nutrition.data.remote.dto.UserMetricsDto> $completion);
    
    @retrofit2.http.GET(value = "api/foods/search")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchFood(@retrofit2.http.Query(value = "query")
    @org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.vitality.nutrition.data.remote.dto.FoodItemDto>> $completion);
    
    @retrofit2.http.GET(value = "api/foods/scan/{barcode}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object scanBarcode(@retrofit2.http.Path(value = "barcode")
    @org.jetbrains.annotations.NotNull()
    java.lang.String barcode, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.vitality.nutrition.data.remote.dto.FoodItemDto> $completion);
    
    @retrofit2.http.GET(value = "api/meals")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMeals(@retrofit2.http.Query(value = "date")
    @org.jetbrains.annotations.NotNull()
    java.lang.String date, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.vitality.nutrition.data.remote.dto.MealLogDto>> $completion);
    
    @retrofit2.http.POST(value = "api/meals")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object logMeal(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.remote.dto.MealLogDto dto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.vitality.nutrition.data.remote.dto.MealLogDto> $completion);
    
    @retrofit2.http.PUT(value = "api/meals/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateMeal(@retrofit2.http.Path(value = "id")
    long id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.vitality.nutrition.data.remote.dto.MealLogDto dto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.vitality.nutrition.data.remote.dto.MealLogDto> $completion);
    
    @retrofit2.http.DELETE(value = "api/meals/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteMeal(@retrofit2.http.Path(value = "id")
    long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @retrofit2.http.GET(value = "api/meals/summary")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCalorieSummary(@retrofit2.http.Query(value = "date")
    @org.jetbrains.annotations.NotNull()
    java.lang.String date, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.vitality.nutrition.data.remote.dto.CalorieSummaryDto> $completion);
}