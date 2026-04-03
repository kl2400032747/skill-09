package com.university.studentexception.service;

import com.university.studentexception.exception.StudentNotFoundException;
import com.university.studentexception.model.Student;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {

    // In-memory student data
    private static final List<Student> students = Arrays.asList(
        new Student(1, "Aarav Sharma",  "B.Tech Computer Science", "aarav@university.in"),
        new Student(2, "Priya Nair",    "BCA Data Science",        "priya@university.in"),
        new Student(3, "Rahul Verma",   "M.Tech AI & ML",          "rahul@university.in"),
        new Student(4, "Sneha Iyer",    "B.Sc Information Technology", "sneha@university.in"),
        new Student(5, "Kiran Patel",   "MCA Cyber Security",      "kiran@university.in")
    );

    // Get student by ID — throws StudentNotFoundException if not found
    public Student getStudentById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // Get all students
    public List<Student> getAllStudents() {
        return students;
    }
}
