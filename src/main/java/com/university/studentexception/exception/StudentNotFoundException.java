package com.university.studentexception.exception;

// Task 1: Custom exception class named StudentNotFoundException
public class StudentNotFoundException extends RuntimeException {

    private int studentId;

    public StudentNotFoundException(int studentId) {
        super("Student not found with ID: " + studentId);
        this.studentId = studentId;
    }

    public StudentNotFoundException(String message) {
        super(message);
    }

    public int getStudentId() {
        return studentId;
    }
}
