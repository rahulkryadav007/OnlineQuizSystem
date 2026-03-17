package com.quizsystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// This entity stores each individual answer a user gives during a quiz
@Entity
@Table(name = "quiz_attempts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuizAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Which user attempted this question
    // @ManyToOne means many attempts can belong to one user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Which question was answered
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    // What answer the user selected (A, B, C, or D)
    @Column(nullable = false, length = 1)
    private String selectedAnswer;

    // Was the answer correct? (true = correct, false = wrong)
    @Column(nullable = false)
    private boolean isCorrect;

    // Which quiz session this belongs to (a UUID string)
    @Column(nullable = false, length = 50)
    private String sessionId;

    @Column(nullable = false)
    private LocalDateTime attemptedAt = LocalDateTime.now();
}
