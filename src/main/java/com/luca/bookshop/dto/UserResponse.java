package com.luca.bookshop.dto;

import com.luca.bookshop.model.Role;

public record UserResponse(
        Long id,
        String username,
        Role role
) {
}
