package com.example.backend.model;

public class ChatRequest {
    private String message;
    private Long employeeId;

    public ChatRequest() {
    }

    public ChatRequest(String message, Long employeeId) {
        this.message = message;
        this.employeeId = employeeId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
}
