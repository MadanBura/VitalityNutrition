package com.vitality.nutrition.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vitality.nutrition.dto.MealLogDto;
import com.vitality.nutrition.model.User;
import com.vitality.nutrition.repository.UserRepository;
import com.vitality.nutrition.repository.MealRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class MealControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MealRepository mealRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() {
        mealRepository.deleteAll();
        userRepository.deleteAll();

        // Create test user 'sarah@example.com' that WithMockUser uses
        User user = new User();
        user.setEmail("sarah@example.com");
        user.setPassword("encodedPassword");
        user.setName("sarah");
        user.setRole("USER");
        userRepository.save(user);
    }

    @Test
    @WithMockUser(username = "sarah@example.com")
    public void testLogMealSuccess() throws Exception {
        MealLogDto dto = new MealLogDto(null, "Avocado Toast", 340, 10, 20, 15, LocalDate.now(), "Breakfast", 1.0f);

        mockMvc.perform(post("/api/meals")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title", is("Avocado Toast")))
                .andExpect(jsonPath("$.calories", is(340)));
    }

    @Test
    @WithMockUser(username = "sarah@example.com")
    public void testLogMealInvalidCalories() throws Exception {
        MealLogDto dto = new MealLogDto(null, "Avocado Toast", -10, 10, 20, 15, LocalDate.now(), "Breakfast", 1.0f);

        mockMvc.perform(post("/api/meals")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success", is(false)))
                .andExpect(jsonPath("$.errorCode", is("INVALID_CALORIES")))
                .andExpect(jsonPath("$.message", is("Calories must be a positive number.")));
    }

    @Test
    @WithMockUser(username = "sarah@example.com")
    public void testLogMealEmptyTitle() throws Exception {
        MealLogDto dto = new MealLogDto(null, "", 340, 10, 20, 15, LocalDate.now(), "Breakfast", 1.0f);

        mockMvc.perform(post("/api/meals")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success", is(false)))
                .andExpect(jsonPath("$.errorCode", is("INVALID_MEAL_NAME")));
    }

    @Test
    @WithMockUser(username = "sarah@example.com")
    public void testLogMealNullDate() throws Exception {
        MealLogDto dto = new MealLogDto(null, "Avocado Toast", 340, 10, 20, 15, null, "Breakfast", 1.0f);

        mockMvc.perform(post("/api/meals")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success", is(false)))
                .andExpect(jsonPath("$.errorCode", is("INVALID_DATE")));
    }
}
