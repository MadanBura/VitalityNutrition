package com.vitality.nutrition.service;

import com.vitality.nutrition.dto.RegisterRequest;
import com.vitality.nutrition.model.User;
import com.vitality.nutrition.model.UserMetrics;
import com.vitality.nutrition.repository.UserRepository;
import com.vitality.nutrition.repository.UserMetricsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMetricsRepository userMetricsRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private RegisterRequest request;

    @BeforeEach
    public void setUp() {
        request = new RegisterRequest();
        request.setEmail("sarah@example.com");
        request.setPassword("Password123!");
        request.setName("sarah");
        request.setHeightCm(165.5f);
        request.setWeightKg(62.0f);
        request.setAgeYears(30);
    }

    @Test
    public void testRegisterUserSuccess() {
        when(userRepository.existsByEmail(request.getEmail())).thenReturn(false);
        when(passwordEncoder.encode(request.getPassword())).thenReturn("encodedPassword");
        
        User mockUser = new User();
        mockUser.setEmail(request.getEmail());
        mockUser.setPassword("encodedPassword");
        mockUser.setName(request.getName());
        
        when(userRepository.save(any(User.class))).thenReturn(mockUser);

        User result = userService.registerUser(request);

        assertNotNull(result);
        assertEquals(request.getEmail(), result.getEmail());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    public void testRegisterUserDuplicateEmailThrowsException() {
        when(userRepository.existsByEmail(request.getEmail())).thenReturn(true);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.registerUser(request);
        });

        assertTrue(exception.getMessage().contains("Email already registered"));
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    public void testUpdateMetricsSuccess() {
        User existingUser = new User();
        existingUser.setEmail("sarah@example.com");
        UserMetrics existingMetrics = new UserMetrics();
        existingUser.setMetrics(existingMetrics);

        when(userRepository.findByEmail("sarah@example.com")).thenReturn(Optional.of(existingUser));

        UserMetrics newMetrics = new UserMetrics();
        newMetrics.setHeightCm(168.0f);
        newMetrics.setWeightKg(65.0f);
        newMetrics.setAgeYears(31);

        UserMetrics result = userService.updateMetrics("sarah@example.com", newMetrics);

        assertNotNull(result);
        assertEquals(168.0f, result.getHeightCm());
        assertEquals(65.0f, result.getWeightKg());
        verify(userMetricsRepository, times(1)).save(any(UserMetrics.class));
    }
}
