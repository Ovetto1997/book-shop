package com.luca.bookshop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record BookDto(
        Integer id,
        String title,
        String author,
        String datePublishing
) {
}
