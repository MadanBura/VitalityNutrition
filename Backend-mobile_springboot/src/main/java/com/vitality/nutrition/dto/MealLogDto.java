package com.vitality.nutrition.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class MealLogDto {
    private Long id;

    @NotBlank(message = "Meal name cannot be empty or exceed 50 characters.")
    @Size(max = 50, message = "Meal name cannot be empty or exceed 50 characters.")
    private String title;

    @NotNull(message = "Calories must be a positive number.")
    @Positive(message = "Calories must be a positive number.")
    private Integer calories;

    private Integer proteinGrams;
    private Integer carbGrams;
    private Integer fatGrams;

    @NotNull(message = "Invalid date format.")
    private LocalDate date;
    private String mealType;
    private Float servingMultiplier;

    public MealLogDto() {}

    public MealLogDto(Long id, String title, Integer calories, Integer proteinGrams, Integer carbGrams, Integer fatGrams, LocalDate date, String mealType, Float servingMultiplier) {
        this.id = id;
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
