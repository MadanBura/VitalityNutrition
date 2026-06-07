package com.vitality.nutrition.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "meal_logs")
public class MealLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String title;

    private Integer calories;
    private Integer proteinGrams;
    private Integer carbGrams;
    private Integer fatGrams;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private String mealType; // "Breakfast", "Lunch", "Dinner", "Snack"

    private Float servingMultiplier = 1.0f;

    public MealLog() {}

    public MealLog(User user, String title, Integer calories, Integer proteinGrams, Integer carbGrams, Integer fatGrams, LocalDate date, String mealType, Float servingMultiplier) {
        this.user = user;
        this.title = title;
        this.calories = calories;
        this.proteinGrams = proteinGrams;
        this.carbGrams = carbGrams;
        this.fatGrams = fatGrams;
        this.date = date;
        this.mealType = mealType;
        this.servingMultiplier = servingMultiplier;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getCalories() {
        return calories;
    }

    public void setCalories(Integer calories) {
        this.calories = calories;
    }

    public Integer getProteinGrams() {
        return proteinGrams;
    }

    public void setProteinGrams(Integer proteinGrams) {
        this.proteinGrams = proteinGrams;
    }

    public Integer getCarbGrams() {
        return carbGrams;
    }

    public void setCarbGrams(Integer carbGrams) {
        this.carbGrams = carbGrams;
    }

    public Integer getFatGrams() {
        return fatGrams;
    }

    public void setFatGrams(Integer fatGrams) {
        this.fatGrams = fatGrams;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getMealType() {
        return mealType;
    }

    public void setMealType(String mealType) {
        this.mealType = mealType;
    }

    public Float getServingMultiplier() {
        return servingMultiplier;
    }

    public void setServingMultiplier(Float servingMultiplier) {
        this.servingMultiplier = servingMultiplier;
    }
}
