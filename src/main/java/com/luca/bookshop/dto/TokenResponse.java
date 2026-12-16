package com.luca.bookshop.dto;

public record TokenResponse(
        String token,
        String tokenType,
        long expiresInSeconds
) {
}
