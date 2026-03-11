package com.example.student_management.service;

import com.example.student_management.model.Student;
import com.example.student_management.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student addStudent(Student student) {

        if(repository.findByEmail(student.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }
}