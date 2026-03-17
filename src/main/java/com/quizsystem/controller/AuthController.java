package com.quizsystem.controller;

import com.quizsystem.dto.AuthResponse;
import com.quizsystem.dto.LoginRequest;
import com.quizsystem.dto.RegisterRequest;
import com.quizsystem.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// @RestController means this class handles HTTP requests and returns JSON
// @RequestMapping sets the base URL for all endpoints in this class
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // POST /api/auth/register - Register a new user
    // @Valid triggers the validation annotations on RegisterRequest
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        // Return 201 Created status
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // POST /api/auth/login - Login an existing user
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
