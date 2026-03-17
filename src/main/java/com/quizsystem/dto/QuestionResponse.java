package com.quizsystem.dto;

import com.quizsystem.model.Question;
import lombok.Data;

// DTO for sending question data to users
// IMPORTANT: We do NOT include the correct answer when sending to users (they shouldn't see it!)
@Data
public class QuestionResponse {
    private Long id;
    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String category;
    private Question.Difficulty difficulty;
    // Note: correctAnswer is intentionally NOT included here
}
