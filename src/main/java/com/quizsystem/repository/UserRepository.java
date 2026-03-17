package com.quizsystem.repository;

import com.quizsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// Repository = the layer that talks to the database
// JpaRepository gives us free CRUD methods: save(), findById(), findAll(), delete(), etc.
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Data JPA automatically writes SQL for methods following naming conventions
    // This becomes: SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);

    // This becomes: SELECT COUNT(*) > 0 FROM users WHERE email = ?
    boolean existsByEmail(String email);
}
