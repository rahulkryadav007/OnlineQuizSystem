package com.quizsystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// This entity maps to the "questions" table in the database
@Entity
@Table(name = "questions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The actual quiz question text
    @Column(nullable = false, length = 500)
    private String questionText;

    // Four options for the question (multiple choice)
    @Column(nullable = false, length = 200)
    private String optionA;

    @Column(nullable = false, length = 200)
    private String optionB;

    @Column(nullable = false, length = 200)
    private String optionC;

    @Column(nullable = false, length = 200)
    private String optionD;

    // The correct answer - should be "A", "B", "C", or "D"
    @Column(nullable = false, length = 1)
    private String correctAnswer;

    // Category of the question (e.g., "Java", "Spring", "General")
    @Column(length = 100)
    private String category;

    // Difficulty: EASY, MEDIUM, HARD
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty = Difficulty.MEDIUM;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum Difficulty {
        EASY, MEDIUM, HARD
    }
}
