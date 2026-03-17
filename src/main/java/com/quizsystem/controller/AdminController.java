package com.quizsystem.controller;

import com.quizsystem.dto.QuestionRequest;
import com.quizsystem.dto.QuestionResponse;
import com.quizsystem.model.Question;
import com.quizsystem.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

// This controller is for ADMIN users only
// The SecurityConfig already restricts /api/admin/** to ADMIN role
@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')") // Double security: method-level check
public class AdminController {

    @Autowired
    private QuestionService questionService;

    // POST /api/admin/questions - Add a new question
    @PostMapping("/questions")
    public ResponseEntity<QuestionResponse> addQuestion(@Valid @RequestBody QuestionRequest request) {
        QuestionResponse response = questionService.addQuestion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET /api/admin/questions - Get all questions WITH correct answers (admin view)
    @GetMapping("/questions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions = questionService.getAllQuestionsForAdmin();
        return ResponseEntity.ok(questions);
    }

    // PUT /api/admin/questions/{id} - Update a question
    @PutMapping("/questions/{id}")
    public ResponseEntity<QuestionResponse> updateQuestion(
            @PathVariable Long id,
            @Valid @RequestBody QuestionRequest request) {
        QuestionResponse response = questionService.updateQuestion(id, request);
        return ResponseEntity.ok(response);
    }

    // DELETE /api/admin/questions/{id} - Delete a question
    @DeleteMapping("/questions/{id}")
    public ResponseEntity<Map<String, String>> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.ok(Map.of("message", "Question deleted successfully"));
    }
}
