package com.quizmaster.dto;

import java.util.Map;

public class QuizSubmission {

    private String studentEmail;
    private Map<Long, String> answers;

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public Map<Long, String> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<Long, String> answers) {
        this.answers = answers;
    }
}