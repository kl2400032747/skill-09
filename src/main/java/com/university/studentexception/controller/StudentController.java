package com.university.studentexception.controller;

import com.university.studentexception.exception.InvalidInputException;
import com.university.studentexception.model.Student;
import com.university.studentexception.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Task 2: REST endpoint /student/{id} — throws StudentNotFoundException for invalid ID
    @GetMapping("/student/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable String id) {

        // Task 8: Validate input — throws InvalidInputException if non-numeric
        int studentId;
        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("id",
                "Invalid input: '" + id + "' is not a valid student ID. Please provide a numeric value.");
        }

        // Validate positive number
        if (studentId <= 0) {
            throw new InvalidInputException("id",
                "Invalid input: Student ID must be a positive number. Received: " + studentId);
        }

        Student student = studentService.getStudentById(studentId);
        return ResponseEntity.ok(student);
    }

    // Get all students
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Task 8: Endpoint to test InvalidInputException with bad query param
    @GetMapping("/student/search")
    public ResponseEntity<Student> searchStudent(@RequestParam String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("name", "Student name cannot be empty.");
        }
        if (name.matches(".*\\d.*")) {
            throw new InvalidInputException("name",
                "Invalid input: Name '" + name + "' contains numbers. Only alphabets allowed.");
        }
        return studentService.getAllStudents().stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new InvalidInputException("name",
                        "No student found with name containing: " + name));
    }
}
