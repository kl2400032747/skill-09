package com.university.studentexception.model;

import java.time.LocalDateTime;

public class ErrorResponse {
    private LocalDateTime timestamp;
    private String message;
    private int statusCode;
    private String error;
    private String path;

    public ErrorResponse(String message, int statusCode, String error, String path) {
        this.timestamp = LocalDateTime.now();
        this.message = message;
        this.statusCode = statusCode;
        this.error = error;
        this.path = path;
    }

    // Getters
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getMessage() { return message; }
    public int getStatusCode() { return statusCode; }
    public String getError() { return error; }
    public String getPath() { return path; }
}
