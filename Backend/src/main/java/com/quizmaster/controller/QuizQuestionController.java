
package com.quizmaster.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.quizmaster.entity.QuizQuestion;
import com.quizmaster.service.QuizQuestionService;

@CrossOrigin(origins = {
    "http://localhost:5500",
    "http://127.0.0.1:5500"
})
@RestController
@RequestMapping("/questions")
public class QuizQuestionController {

    private final QuizQuestionService service;

    public QuizQuestionController(QuizQuestionService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public QuizQuestion addQuestion(@RequestBody QuizQuestion question) {
        return service.addQuestion(question);
    }

    @GetMapping("/all")
    public List<QuizQuestion> getAllQuestions() {
        return service.getAllQuestions();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteQuestion(@PathVariable Long id) {
        service.deleteQuestion(id);
        return "Question deleted successfully!";
    }
}

