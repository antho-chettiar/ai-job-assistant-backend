package com.antho.aijobassistant.controller;

import com.antho.aijobassistant.dto.LoginRequest;
import com.antho.aijobassistant.dto.RegisterRequest;
import com.antho.aijobassistant.dto.AuthResponse;
import com.antho.aijobassistant.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections; // <-- required import

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.ok().body(
                Collections.singletonMap("message", "User registered successfully!")
        );
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            String token = authService.login(request);
            return ResponseEntity.ok(Collections.singletonMap("token", token));
        } catch (RuntimeException ex) {
            return ResponseEntity.status(400).body(Collections.singletonMap("error", ex.getMessage()));
        }
    }
}
