package com.quizsystem.dto;

import lombok.Data;
import java.time.LocalDateTime;

// DTO for sending quiz result back to the user
@Data
public class ResultResponse {
    private Long id;
    private String sessionId;
    private int totalQuestions;
    private int correctAnswers;
    private int wrongAnswers;
    private double scorePercentage;
    private boolean passed;
    private String message;  // e.g., "Congratulations! You passed!" or "Better luck next time!"
    private LocalDateTime completedAt;
}
