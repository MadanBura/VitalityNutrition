package com.vitality.nutrition.dto;

public class CalorieSummaryDto {
    private Integer totalCalories;
    private Integer totalProteinGrams;
    private Integer totalCarbGrams;
    private Integer totalFatGrams;

    private Integer targetCalories;
    private Integer targetProteinGrams;
    private Integer targetCarbGrams;
    private Integer targetFatGrams;

    public CalorieSummaryDto() {}

    public CalorieSummaryDto(Integer totalCalories, Integer totalProteinGrams, Integer totalCarbGrams, Integer totalFatGrams,
                             Integer targetCalories, Integer targetProteinGrams, Integer targetCarbGrams, Integer targetFatGrams) {
        this.totalCalories = totalCalories;
        this.totalProteinGrams = totalProteinGrams;
        this.totalCarbGrams = totalCarbGrams;
        this.totalFatGrams = totalFatGrams;
        this.targetCalories = targetCalories;
        this.targetProteinGrams = targetProteinGrams;
        this.targetCarbGrams = targetCarbGrams;
        this.targetFatGrams = targetFatGrams;
    }

    public Integer getTotalCalories() {
        return totalCalories;
    }

    public void setTotalCalories(Integer totalCalories) {
        this.totalCalories = totalCalories;
    }

    public Integer getTotalProteinGrams() {
        return totalProteinGrams;
    }

    public void setTotalProteinGrams(Integer totalProteinGrams) {
        this.totalProteinGrams = totalProteinGrams;
    }

    public Integer getTotalCarbGrams() {
        return totalCarbGrams;
    }

    public void setTotalCarbGrams(Integer totalCarbGrams) {
        this.totalCarbGrams = totalCarbGrams;
    }

    public Integer getTotalFatGrams() {
        return totalFatGrams;
    }

    public void setTotalFatGrams(Integer totalFatGrams) {
        this.totalFatGrams = totalFatGrams;
    }

    public Integer getTargetCalories() {
        return targetCalories;
    }

    public void setTargetCalories(Integer targetCalories) {
        this.targetCalories = targetCalories;
    }

    public Integer getTargetProteinGrams() {
        return targetProteinGrams;
    }

    public void setTargetProteinGrams(Integer targetProteinGrams) {
        this.targetProteinGrams = targetProteinGrams;
    }

    public Integer getTargetCarbGrams() {
        return targetCarbGrams;
    }

    public void setTargetCarbGrams(Integer targetCarbGrams) {
        this.targetCarbGrams = targetCarbGrams;
    }

    public Integer getTargetFatGrams() {
        return targetFatGrams;
    }

    public void setTargetFatGrams(Integer targetFatGrams) {
        this.targetFatGrams = targetFatGrams;
    }
}
