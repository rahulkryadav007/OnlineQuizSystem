package com.quizsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

// DTO for submitting all answers at once (bulk submission)
@Data
public class QuizSubmitRequest {

    @NotBlank(message = "Session ID is required")
    private String sessionId;

    @NotEmpty(message = "Answers list cannot be empty")
    private List<QuizAnswerRequest> answers;
}
