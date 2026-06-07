package com.vitality.nutrition.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

public class JwtUtilTest {

    private JwtUtil jwtUtil;
    private final String secret = "YzN2dFpYSnBkR2x5ZEdWeUtITmxZM0psZEc5eVpXNXJjM0JoZEdVZ2FXNWpiR2xuYlhObFkyeDFkR2xrY3c9PQ==";

    @BeforeEach
    public void setUp() {
        jwtUtil = new JwtUtil();
        ReflectionTestUtils.setField(jwtUtil, "secretString", secret);
        ReflectionTestUtils.setField(jwtUtil, "jwtExpirationMs", 3600000L); // 1 hour
    }

    @Test
    public void testGenerateAndValidateToken() {
        String email = "test@example.com";
        String token = jwtUtil.generateToken(email);

        assertNotNull(token);
        assertEquals(email, jwtUtil.extractUsername(token));
        assertTrue(jwtUtil.validateToken(token, email));
        assertFalse(jwtUtil.validateToken(token, "other@example.com"));
    }
}
