package com.vitality.nutrition.controller;

import com.vitality.nutrition.config.JwtUtil;
import com.vitality.nutrition.dto.LoginRequest;
import com.vitality.nutrition.dto.LoginResponse;
import com.vitality.nutrition.dto.RegisterRequest;
import com.vitality.nutrition.model.User;
import com.vitality.nutrition.model.UserMetrics;
import com.vitality.nutrition.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        User registered = userService.registerUser(request);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User registered successfully");
        response.put("email", registered.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        Optional<User> userOpt = userService.findByEmail(request.getEmail());
        if (userOpt.isPresent() && passwordEncoder.matches(request.getPassword(), userOpt.get().getPassword())) {
            User u = userOpt.get();
            String token = jwtUtil.generateToken(u.getEmail());
            return ResponseEntity.ok(new LoginResponse(token, u.getEmail(), u.getName(), u.getRole()));
        } else {
            throw new BadCredentialsException("Invalid email or password");
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(Principal principal) {
        Map<String, String> response = new HashMap<>();
        response.put("message", "User logged out successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(Principal principal) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return userService.findByEmail(principal.getName())
                .map(u -> ResponseEntity.ok(u))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/metrics")
    public ResponseEntity<?> updateMetrics(Principal principal, @RequestBody UserMetrics metrics) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        try {
            UserMetrics updated = userService.updateMetrics(principal.getName(), metrics);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            Map<String, String> err = new HashMap<>();
            err.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        }
    }
}
