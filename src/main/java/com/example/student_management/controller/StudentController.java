package com.example.student_management.controller;

import com.example.student_management.model.Student;
import com.example.student_management.service.StudentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String showHomePage(Model model) {

        model.addAttribute("student", new Student());
        model.addAttribute("students", service.getAllStudents());

        return "home";
    }

    @PostMapping("/students")
    public String registerStudent(@ModelAttribute Student student) {

        service.addStudent(student);

        return "redirect:/";
    }
}