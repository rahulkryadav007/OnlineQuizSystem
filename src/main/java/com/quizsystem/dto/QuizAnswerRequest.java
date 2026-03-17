package com.quizsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

// DTO for submitting a single answer during a quiz
@Data
public class QuizAnswerRequest {

    @NotNull(message = "Question ID is required")
    private Long questionId;

    // The answer user selected: A, B, C, or D
    @NotBlank(message = "Selected answer is required")
    @Pattern(regexp = "[ABCD]", message = "Answer must be A, B, C, or D")
    private String selectedAnswer;

    // Session ID groups all answers of one quiz together
    @NotBlank(message = "Session ID is required")
    private String sessionId;
}
