package com.quizsystem.repository;

import com.quizsystem.model.QuizAttempt;
import com.quizsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, Long> {

    // Get all attempts for a specific quiz session
    List<QuizAttempt> findBySessionId(String sessionId);

    // Get all attempts made by a specific user
    List<QuizAttempt> findByUser(User user);

    // Check if user already answered a question in this session (avoid duplicates)
    boolean existsByUserAndQuestionIdAndSessionId(User user, Long questionId, String sessionId);
}
