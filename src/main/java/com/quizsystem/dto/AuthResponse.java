package com.quizsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// DTO sent back to user after successful login or registration
@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;       // JWT token - user must send this in every request
    private String email;
    private String firstName;
    private String role;        // USER or ADMIN
}
