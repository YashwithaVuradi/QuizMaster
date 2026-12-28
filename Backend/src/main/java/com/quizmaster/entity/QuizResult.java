package com.quizmaster.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class QuizResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentEmail;
    private int totalQuestions;
    private int score;

    public QuizResult() {
    }

    public QuizResult(String studentEmail, int totalQuestions, int score) {
        this.studentEmail = studentEmail;
        this.totalQuestions = totalQuestions;
        this.score = score;
    }

    public Long getId() {
        return id;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getScore() {
        return score;
    }
}