package com.quizsystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// This entity stores the final result/score of a complete quiz session
@Entity
@Table(name = "results")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Which user took this quiz
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Unique session ID for this quiz attempt (same as in QuizAttempt)
    @Column(nullable = false, unique = true, length = 50)
    private String sessionId;

    // Total number of questions in the quiz
    @Column(nullable = false)
    private int totalQuestions;

    // How many the user got right
    @Column(nullable = false)
    private int correctAnswers;

    // How many were wrong
    @Column(nullable = false)
    private int wrongAnswers;

    // Score as a percentage (e.g., 75.0 means 75%)
    @Column(nullable = false)
    private double scorePercentage;

    // Pass or Fail (pass if score >= 60%)
    @Column(nullable = false)
    private boolean passed;

    @Column(nullable = false)
    private LocalDateTime completedAt = LocalDateTime.now();
}
