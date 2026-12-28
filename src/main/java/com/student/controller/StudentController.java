package com.student.controller;

import com.student.model.Student;
import com.student.service.StudentService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Welcome to Student Management System and all of you";
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable int id) {

        Student student = service.getStudentById(id);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(student);
    }

    @PostMapping("/students")
    public ResponseEntity<String> addStudent(
            @RequestBody Student student) {

        if (!service.addStudent(student)) {
            return ResponseEntity.status(409)
                    .body("Student ID already exists");
        }

        return ResponseEntity.status(201)
                .body("Student added successfully");
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<String> updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        if (!service.updateStudent(id, student)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                "Student updated successfully");
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable int id) {

        if (!service.deleteStudent(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                "Student deleted successfully");
    }
}