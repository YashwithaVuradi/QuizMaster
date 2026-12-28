
package com.quizmaster.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.quizmaster.entity.QuizQuestion;
import com.quizmaster.repository.QuizQuestionRepository;

@Service
public class QuizQuestionService {

    private final QuizQuestionRepository repository;

    public QuizQuestionService(QuizQuestionRepository repository) {
        this.repository = repository;
    }

    public QuizQuestion addQuestion(QuizQuestion question) {
        return repository.save(question);
    }

    public List<QuizQuestion> getAllQuestions() {
        return repository.findAll();
    }

    public void deleteQuestion(Long id) {
    if (repository.existsById(id)) {
        repository.deleteById(id);
    } else {
        throw new RuntimeException("Question not found with ID: " + id);
    }
}
}

