package com.quizsystem.controller;

import com.quizsystem.dto.QuestionResponse;
import com.quizsystem.dto.QuizSubmitRequest;
import com.quizsystem.dto.ResultResponse;
import com.quizsystem.service.QuestionService;
import com.quizsystem.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

// This controller handles all quiz-related actions for regular users
@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    @Autowired
    private QuestionService questionService;

    @Autowired
    private QuizService quizService;

    // GET /api/quiz/start - Get a unique session ID to start a quiz
    // The frontend must use this session ID when submitting answers
    @GetMapping("/start")
    public ResponseEntity<Map<String, String>> startQuiz() {
        // Generate a unique session ID for this quiz attempt
        String sessionId = UUID.randomUUID().toString();
        return ResponseEntity.ok(Map.of(
                "sessionId", sessionId,
                "message", "Quiz started! Use this sessionId when submitting your answers."
        ));
    }

    // GET /api/quiz/questions - Get all questions (without correct answers)
    @GetMapping("/questions")
    public ResponseEntity<List<QuestionResponse>> getQuestions() {
        List<QuestionResponse> questions = questionService.getAllQuestionsForUser();
        return ResponseEntity.ok(questions);
    }

    // GET /api/quiz/questions?category=Java - Get questions filtered by category
    @GetMapping("/questions/category/{category}")
    public ResponseEntity<List<QuestionResponse>> getQuestionsByCategory(@PathVariable String category) {
        List<QuestionResponse> questions = questionService.getQuestionsByCategory(category);
        return ResponseEntity.ok(questions);
    }

    // POST /api/quiz/submit - Submit all answers and get the score
    @PostMapping("/submit")
    public ResponseEntity<ResultResponse> submitQuiz(@Valid @RequestBody QuizSubmitRequest request) {
        ResultResponse result = quizService.submitQuiz(request);
        return ResponseEntity.ok(result);
    }

    // GET /api/quiz/result/{sessionId} - Get result for a specific quiz session
    @GetMapping("/result/{sessionId}")
    public ResponseEntity<ResultResponse> getResult(@PathVariable String sessionId) {
        ResultResponse result = quizService.getResultBySessionId(sessionId);
        return ResponseEntity.ok(result);
    }

    // GET /api/quiz/my-results - Get all quiz results for the logged-in user
    @GetMapping("/my-results")
    public ResponseEntity<List<ResultResponse>> getMyResults() {
        List<ResultResponse> results = quizService.getMyResults();
        return ResponseEntity.ok(results);
    }
}
