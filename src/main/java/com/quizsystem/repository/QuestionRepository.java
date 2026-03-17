package com.quizsystem.repository;

import com.quizsystem.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    // Find all questions in a category (e.g., "Java", "Spring")
    List<Question> findByCategory(String category);

    // Find questions by difficulty level
    List<Question> findByDifficulty(Question.Difficulty difficulty);

    // Find questions by category AND difficulty
    List<Question> findByCategoryAndDifficulty(String category, Question.Difficulty difficulty);
}
