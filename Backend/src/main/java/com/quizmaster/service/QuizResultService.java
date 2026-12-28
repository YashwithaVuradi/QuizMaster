
package com.quizmaster.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.quizmaster.dto.QuizSubmission;
import com.quizmaster.entity.QuizQuestion;
import com.quizmaster.entity.QuizResult;
import com.quizmaster.repository.QuizQuestionRepository;
import com.quizmaster.repository.QuizResultRepository;

@Service
public class QuizResultService {

    private final QuizResultRepository resultRepository;
    private final QuizQuestionRepository questionRepository;

    public QuizResultService(
            QuizResultRepository resultRepository,
            QuizQuestionRepository questionRepository) {
        this.resultRepository = resultRepository;
        this.questionRepository = questionRepository;
    }

    public QuizResult calculateScore(QuizSubmission submission) {

        List<QuizQuestion> questions = questionRepository.findAll();

        int score = 0;

        for (QuizQuestion question : questions) {

            String studentAnswer =
                    submission.getAnswers().get(question.getId());

            if (studentAnswer != null &&
                studentAnswer.equalsIgnoreCase(question.getCorrectAnswer())) {
                score++;
            }
        }

        QuizResult result = new QuizResult(
                submission.getStudentEmail(),
                questions.size(),
                score
        );

        return resultRepository.save(result);
    }

    public List<QuizResult> getStudentHistory(String email) {
        return resultRepository.findByStudentEmail(email);
    }
}
