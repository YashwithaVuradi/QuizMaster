package com.quizmaster.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.quizmaster.entity.QuizResult;
import java.util.List;

public interface QuizResultRepository
        extends JpaRepository<QuizResult, Long> {

    List<QuizResult> findByStudentEmail(String studentEmail);
}