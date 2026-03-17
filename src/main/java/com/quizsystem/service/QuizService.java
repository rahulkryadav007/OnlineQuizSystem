package com.quizsystem.service;

import com.quizsystem.dto.QuizAnswerRequest;
import com.quizsystem.dto.QuizSubmitRequest;
import com.quizsystem.dto.ResultResponse;
import com.quizsystem.exception.BadRequestException;
import com.quizsystem.exception.ResourceNotFoundException;
import com.quizsystem.model.Question;
import com.quizsystem.model.QuizAttempt;
import com.quizsystem.model.Result;
import com.quizsystem.model.User;
import com.quizsystem.repository.QuizAttemptRepository;
import com.quizsystem.repository.ResultRepository;
import com.quizsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizService {

    @Autowired
    private QuizAttemptRepository quizAttemptRepository;

    @Autowired
    private ResultRepository resultRepository;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private UserRepository userRepository;

    // Submit all quiz answers at once and calculate the score
    // @Transactional means all database operations succeed or all fail together
    @Transactional
    public ResultResponse submitQuiz(QuizSubmitRequest request) {
        // Get the currently logged-in user
        User currentUser = getCurrentUser();

        String sessionId = request.getSessionId();

        // Check if this session was already submitted
        if (resultRepository.findBySessionId(sessionId).isPresent()) {
            throw new BadRequestException("This quiz session has already been submitted");
        }

        int correctCount = 0;
        int totalCount = request.getAnswers().size();

        // Process each answer
        for (QuizAnswerRequest answerRequest : request.getAnswers()) {
            // Get the question from database
            Question question = questionService.getQuestionById(answerRequest.getQuestionId());

            // Check if user already answered this question in this session
            if (quizAttemptRepository.existsByUserAndQuestionIdAndSessionId(
                    currentUser, answerRequest.getQuestionId(), sessionId)) {
                throw new BadRequestException("You already answered question ID: " + answerRequest.getQuestionId());
            }

            // Check if the answer is correct (compare ignoring case)
            boolean isCorrect = question.getCor rectAnswer()
                    .equalsIgnoreCase(answerRequest.getSelectedAnswer());

            if (isCorrect) {
                correctCount++;
            }

            // Save this individual answer attempt
            QuizAttempt attempt = new QuizAttempt();
            attempt.setUser(currentUser);
            attempt.setQuestion(question);
            attempt.setSelectedAnswer(answerRequest.getSelectedAnswer().toUpperCase());
            attempt.setCorrect(isCorrect);
            attempt.setSessionId(sessionId);

            quizAttemptRepository.save(attempt);
        }

        // Calculate score
        int wrongCount = totalCount - correctCount;
        double scorePercentage = totalCount > 0
                ? Math.round(((double) correctCount / totalCount) * 100.0 * 10.0) / 10.0
                : 0.0;

        // Passing score is 60%
        boolean passed = scorePercentage >= 60.0;

        // Save the final result
        Result result = new Result();
        result.setUser(currentUser);
        result.setSessionId(sessionId);
        result.setTotalQuestions(totalCount);
        result.setCorrectAnswers(correctCount);
        result.setWrongAnswers(wrongCount);
        result.setScorePercentage(scorePercentage);
        result.setPassed(passed);

        Result savedResult = resultRepository.save(result);

        // Return the result response
        return convertToResultResponse(savedResult);
    }

    // Get a specific quiz result by session ID
    public ResultResponse getResultBySessionId(String sessionId) {
        User currentUser = getCurrentUser();

        Result result = resultRepository.findByUserAndSessionId(currentUser, sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Result not found for session: " + sessionId));

        return convertToResultResponse(result);
    }

    // Get all results for the currently logged-in user
    public List<ResultResponse> getMyResults() {
        User currentUser = getCurrentUser();
        List<Result> results = resultRepository.findByUserOrderByCompletedAtDesc(currentUser);

        return results.stream()
                .map(this::convertToResultResponse)
                .collect(Collectors.toList());
    }

    // Get the currently logged-in user from Spring Security context
    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
    }

    // Convert Result entity to ResultResponse DTO
    private ResultResponse convertToResultResponse(Result result) {
        ResultResponse response = new ResultResponse();
        response.setId(result.getId());
        response.setSessionId(result.getSessionId());
        response.setTotalQuestions(result.getTotalQuestions());
        response.setCorrectAnswers(result.getCorrectAnswers());
        response.setWrongAnswers(result.getWrongAnswers());
        response.setScorePercentage(result.getScorePercentage());
        response.setPassed(result.isPassed());
        response.setCompletedAt(result.getCompletedAt());

        // Set a friendly message
        if (result.isPassed()) {
            response.setMessage("🎉 Congratulations! You passed with " + result.getScorePercentage() + "%");
        } else {
            response.setMessage("😔 You scored " + result.getScorePercentage() + "%. You need 60% to pass. Keep practicing!");
        }

        return response;
    }
}
