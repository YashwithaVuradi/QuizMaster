
package com.quizmaster.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.quizmaster.entity.QuizResult;
import com.quizmaster.service.QuizResultService;

@CrossOrigin(origins = "http://localhost:5500")
@RestController
@RequestMapping("/results")
public class QuizResultController {

    private final QuizResultService service;

    public QuizResultController(QuizResultService service) {
        this.service = service;
    }

    @PostMapping("/submit")
    public QuizResult submitQuiz(
            @RequestBody com.quizmaster.dto.QuizSubmission submission) {
        return service.calculateScore(submission);
    }

    @GetMapping("/history")
    public List<QuizResult> getStudentHistory(@RequestParam String email) {
        return service.getStudentHistory(email);
    }
}
