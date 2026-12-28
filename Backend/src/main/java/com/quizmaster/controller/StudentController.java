
package com.quizmaster.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import jakarta.validation.Valid;

import com.quizmaster.entity.Student;
import com.quizmaster.service.StudentService;
import com.quizmaster.dto.LoginRequest;

@CrossOrigin(origins = "http://localhost:5500")
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public Student registerStudent(@Valid @RequestBody Student student) {
        return studentService.registerStudent(student);
    }

    @PostMapping("/login")
    public Student loginStudent(@Valid @RequestBody LoginRequest request) {
        return studentService.loginStudent(
                request.getEmail(),
                request.getPassword()
        );
    }
}
