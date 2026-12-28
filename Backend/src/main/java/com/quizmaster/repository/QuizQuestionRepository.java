
package com.quizmaster.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.quizmaster.entity.QuizQuestion;

public interface QuizQuestionRepository
        extends JpaRepository<QuizQuestion, Long> {
}
