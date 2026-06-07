package com.vitality.nutrition.service;

import com.vitality.nutrition.dto.RegisterRequest;
import com.vitality.nutrition.model.User;
import com.vitality.nutrition.model.UserMetrics;
import com.vitality.nutrition.repository.UserRepository;
import com.vitality.nutrition.repository.UserMetricsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMetricsRepository userMetricsRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public User registerUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already registered: " + request.getEmail());
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());
        user.setRole(request.getRole() != null ? request.getRole() : "USER");

        UserMetrics metrics = new UserMetrics();
        metrics.setHeightCm(request.getHeightCm() != null ? request.getHeightCm() : 170.0f);
        metrics.setWeightKg(request.getWeightKg() != null ? request.getWeightKg() : 70.0f);
        metrics.setAgeYears(request.getAgeYears() != null ? request.getAgeYears() : 30);
        metrics.setBiologicalSex(request.getBiologicalSex() != null ? request.getBiologicalSex() : "Male");
        metrics.setActivityLevel(request.getActivityLevel() != null ? request.getActivityLevel() : "Moderate");
        metrics.setTargetGoal(request.getTargetGoal() != null ? request.getTargetGoal() : "Maintain");

        metrics.setMedicalConditions(request.getMedicalConditions() != null ? request.getMedicalConditions() : java.util.Collections.emptyList());
        metrics.setDietaryPreferences(request.getDietaryPreferences() != null ? request.getDietaryPreferences() : java.util.Collections.emptyList());
        metrics.setAllergens(request.getAllergens() != null ? request.getAllergens() : java.util.Collections.emptyList());

        user.setMetrics(metrics);
        return userRepository.save(user);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Transactional
    public UserMetrics updateMetrics(String email, UserMetrics newMetrics) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found with email: " + email));

        UserMetrics metrics = user.getMetrics();
        if (metrics == null) {
            metrics = new UserMetrics();
            metrics.setUser(user);
        }

        metrics.setHeightCm(newMetrics.getHeightCm());
        metrics.setWeightKg(newMetrics.getWeightKg());
        metrics.setAgeYears(newMetrics.getAgeYears());
        metrics.setBiologicalSex(newMetrics.getBiologicalSex());
        metrics.setActivityLevel(newMetrics.getActivityLevel());
        metrics.setTargetGoal(newMetrics.getTargetGoal());
        metrics.setMedicalConditions(newMetrics.getMedicalConditions());
        metrics.setDietaryPreferences(newMetrics.getDietaryPreferences());
        metrics.setAllergens(newMetrics.getAllergens());

        userMetricsRepository.save(metrics);
        return metrics;
    }
}
