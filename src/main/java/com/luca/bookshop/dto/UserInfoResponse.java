package com.luca.bookshop.dto;

import java.time.Instant;
import java.util.List;

public record UserInfoResponse(
        String username,
        List<String> roles,
        Instant expiresAt
) {
}
