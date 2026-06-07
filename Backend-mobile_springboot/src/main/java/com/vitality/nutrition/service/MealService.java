package com.vitality.nutrition.service;

import com.vitality.nutrition.dto.CalorieSummaryDto;
import com.vitality.nutrition.dto.MealLogDto;
import com.vitality.nutrition.model.MealLog;
import com.vitality.nutrition.model.User;
import com.vitality.nutrition.model.UserMetrics;
import com.vitality.nutrition.repository.MealRepository;
import com.vitality.nutrition.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MealService {

    @Autowired
    private MealRepository mealRepository;

    @Autowired
    private UserRepository userRepository;

    public List<MealLogDto> getMealsForDate(String email, LocalDate date) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found with email: " + email));

        return mealRepository.findByUserIdAndDate(user.getId(), date).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public MealLogDto logMeal(String email, MealLogDto dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found with email: " + email));

        MealLog mealLog = new MealLog();
        mealLog.setUser(user);
        mealLog.setTitle(dto.getTitle());
        mealLog.setCalories(dto.getCalories());
        mealLog.setProteinGrams(dto.getProteinGrams());
        mealLog.setCarbGrams(dto.getCarbGrams());
        mealLog.setFatGrams(dto.getFatGrams());
        mealLog.setDate(dto.getDate());
        mealLog.setMealType(dto.getMealType());
        mealLog.setServingMultiplier(dto.getServingMultiplier() != null ? dto.getServingMultiplier() : 1.0f);

        MealLog saved = mealRepository.save(mealLog);
        return mapToDto(saved);
    }

    @Transactional
    public MealLogDto updateMeal(String email, Long id, MealLogDto dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found with email: " + email));

        MealLog mealLog = mealRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Meal log not found with id: " + id));

        if (!mealLog.getUser().getId().equals(user.getId())) {
            throw new SecurityException("Unauthorized modification of meal log");
        }

        mealLog.setTitle(dto.getTitle());
        mealLog.setCalories(dto.getCalories());
        mealLog.setProteinGrams(dto.getProteinGrams());
        mealLog.setCarbGrams(dto.getCarbGrams());
        mealLog.setFatGrams(dto.getFatGrams());
        mealLog.setMealType(dto.getMealType());
        mealLog.setServingMultiplier(dto.getServingMultiplier());

        MealLog saved = mealRepository.save(mealLog);
        return mapToDto(saved);
    }

    @Transactional
    public void deleteMeal(String email, Long id) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found with email: " + email));

        MealLog mealLog = mealRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Meal log not found with id: " + id));

        if (!mealLog.getUser().getId().equals(user.getId())) {
            throw new SecurityException("Unauthorized deletion of meal log");
        }

        mealRepository.delete(mealLog);
    }

    public CalorieSummaryDto getCalorieSummary(String email, LocalDate date) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found with email: " + email));

        List<MealLog> logs = mealRepository.findByUserIdAndDate(user.getId(), date);

        int totalCalories = 0;
        int totalProtein = 0;
        int totalCarbs = 0;
        int totalFats = 0;

        for (MealLog log : logs) {
            float mult = log.getServingMultiplier() != null ? log.getServingMultiplier() : 1.0f;
            totalCalories += Math.round((log.getCalories() != null ? log.getCalories() : 0) * mult);
            totalProtein += Math.round((log.getProteinGrams() != null ? log.getProteinGrams() : 0) * mult);
            totalCarbs += Math.round((log.getCarbGrams() != null ? log.getCarbGrams() : 0) * mult);
            totalFats += Math.round((log.getFatGrams() != null ? log.getFatGrams() : 0) * mult);
        }

        // Calculate targets dynamically using physical metrics
        UserMetrics metrics = user.getMetrics();
        int targetCalories = 2000;
        int targetProtein = 100;
        int targetCarbs = 200;
        int targetFats = 60;

        if (metrics != null) {
            float height = metrics.getHeightCm() != null ? metrics.getHeightCm() : 170f;
            float weight = metrics.getWeightKg() != null ? metrics.getWeightKg() : 70f;
            int age = metrics.getAgeYears() != null ? metrics.getAgeYears() : 30;
            String sex = metrics.getBiologicalSex() != null ? metrics.getBiologicalSex() : "Male";
            String activity = metrics.getActivityLevel() != null ? metrics.getActivityLevel() : "Moderate";
            String goal = metrics.getTargetGoal() != null ? metrics.getTargetGoal() : "Maintain";

            // BMR
            float bmr;
            if ("Male".equalsIgnoreCase(sex)) {
                bmr = (10f * weight) + (6.25f * height) - (5f * age) + 5f;
            } else {
                bmr = (10f * weight) + (6.25f * height) - (5f * age) - 161f;
            }

            // TDEE
            float multiplier = 1.2f;
            if ("Moderate".equalsIgnoreCase(activity)) {
                multiplier = 1.55f;
            } else if ("Active".equalsIgnoreCase(activity)) {
                multiplier = 1.725f;
            }

            float tdee = bmr * multiplier;

            // Daily Calorie Goal
            float calorieGoal = tdee;
            if ("Weight Loss".equalsIgnoreCase(goal)) {
                calorieGoal = tdee - 500f;
            } else if ("Weight Gain".equalsIgnoreCase(goal)) {
                calorieGoal = tdee + 500f;
            }

            targetCalories = Math.round(calorieGoal);
            targetProtein = Math.round(weight * 1.5f);
            targetFats = Math.round((calorieGoal * 0.25f) / 9f);
            
            int proteinCalories = targetProtein * 4;
            int fatCalories = targetFats * 9;
            targetCarbs = Math.max(0, Math.round((calorieGoal - proteinCalories - fatCalories) / 4f));
        }

        return new CalorieSummaryDto(totalCalories, totalProtein, totalCarbs, totalFats,
                targetCalories, targetProtein, targetCarbs, targetFats);
    }

    private MealLogDto mapToDto(MealLog mealLog) {
        return new MealLogDto(
                mealLog.getId(),
                mealLog.getTitle(),
                mealLog.getCalories(),
                mealLog.getProteinGrams(),
                mealLog.getCarbGrams(),
                mealLog.getFatGrams(),
                mealLog.getDate(),
                mealLog.getMealType(),
                mealLog.getServingMultiplier()
        );
    }
}
