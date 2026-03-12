package com.example.loginapp.dto;

public record LoginResponse(
        String status,
        String message,
        Long   userId,    // returned on login so frontend can store it
        String username   // returned on login so frontend can display it
) {
    // Backwards-compatible constructor for register responses (no userId needed)
    public LoginResponse(String status, String message) {
        this(status, message, null, null);
    }
}
