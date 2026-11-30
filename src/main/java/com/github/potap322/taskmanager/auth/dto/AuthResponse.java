package com.github.potap322.taskmanager.auth.dto;

public record AuthResponse(
        String accessToken,
        String tokenType,
        long expiresIn

) {
}
