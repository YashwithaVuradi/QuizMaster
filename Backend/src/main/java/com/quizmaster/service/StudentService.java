
package com.quizmaster.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.quizmaster.entity.Student;
import com.quizmaster.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student registerStudent(Student student) {
        String hashedPassword =
                passwordEncoder.encode(student.getPassword());

        student.setPassword(hashedPassword);

        Student savedStudent = studentRepository.save(student);
        savedStudent.setPassword(null);

        return savedStudent;
    }

    public Student loginStudent(String email, String password) {

    Student student = studentRepository.findByEmail(email)
            .orElseThrow(() ->
                    new RuntimeException("Invalid email or password"));

    if (!passwordEncoder.matches(password, student.getPassword())) {
        throw new RuntimeException("Invalid email or password");
    }

    student.setPassword(null);

    return student;
}
}
