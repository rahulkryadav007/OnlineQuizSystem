package com.quizsystem.service;

import com.quizsystem.dto.QuestionRequest;
import com.quizsystem.dto.QuestionResponse;
import com.quizsystem.exception.ResourceNotFoundException;
import com.quizsystem.model.Question;
import com.quizsystem.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    // Admin adds a new question
    public QuestionResponse addQuestion(QuestionRequest request) {
        // Convert the request DTO to a Question entity
        Question question = new Question();
        question.setQuestionText(request.getQuestionText());
        question.setOptionA(request.getOptionA());
        question.setOptionB(request.getOptionB());
        question.setOptionC(request.getOptionC());
        question.setOptionD(request.getOptionD());
        question.setCorrectAnswer(request.getCorrectAnswer());
        question.setCategory(request.getCategory());
        question.setDifficulty(request.getDifficulty());

        // Save to database
        Question saved = questionRepository.save(question);

        // Convert saved entity back to response DTO
        return convertToResponse(saved);
    }

    // Get all questions (for Admin - includes correct answers)
    public List<Question> getAllQuestionsForAdmin() {
        return questionRepository.findAll();
    }

    // Get all questions (for Users - excludes correct answers)
    public List<QuestionResponse> getAllQuestionsForUser() {
        return questionRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Get questions by category
    public List<QuestionResponse> getQuestionsByCategory(String category) {
        return questionRepository.findByCategory(category)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Get a specific question by ID (throws error if not found)
    public Question getQuestionById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question", "id", id));
    }

    // Update an existing question
    public QuestionResponse updateQuestion(Long id, QuestionRequest request) {
        // Find existing question
        Question question = getQuestionById(id);

        // Update fields
        question.setQuestionText(request.getQuestionText());
        question.setOptionA(request.getOptionA());
        question.setOptionB(request.getOptionB());
        question.setOptionC(request.getOptionC());
        question.setOptionD(request.getOptionD());
        question.setCorrectAnswer(request.getCorrectAnswer());
        question.setCategory(request.getCategory());
        question.setDifficulty(request.getDifficulty());

        Question updated = questionRepository.save(question);
        return convertToResponse(updated);
    }

    // Delete a question
    public void deleteQuestion(Long id) {
        Question question = getQuestionById(id);
        questionRepository.delete(question);
    }

    // Convert Question entity to QuestionResponse DTO (without correct answer)
    private QuestionResponse convertToResponse(Question question) {
        QuestionResponse response = new QuestionResponse();
        response.setId(question.getId());
        response.setQuestionText(question.getQuestionText());
        response.setOptionA(question.getOptionA());
        response.setOptionB(question.getOptionB());
        response.setOptionC(question.getOptionC());
        response.setOptionD(question.getOptionD());
        response.setCategory(question.getCategory());
        response.setDifficulty(question.getDifficulty());
        // NOTE: We do NOT set correctAnswer here - users shouldn't see it!
        return response;
    }
}
