package com.quizsystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// @Entity tells Spring this class maps to a database table
@Entity
// @Table tells it which table to use
@Table(name = "users")
// Lombok annotations to auto-generate getters, setters, constructors, toString
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    // Primary key - auto incremented by database
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @Column defines column properties
    @Column(nullable = false, length = 50)
    private String firstName;

    @Column(nullable = false, length = 50)
    private String lastName;

    // Email must be unique - no two users can have same email
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String password; // This will be stored as a hashed value (BCrypt)

    // Role: USER or ADMIN
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER; // Default role is USER

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Enum inside the class for user roles
    public enum Role {
        USER, ADMIN
    }
}
