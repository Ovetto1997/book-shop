package com.luca.bookshop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record BookRequest(
        @NotBlank(message = "Il titolo è obbligatorio")
        @Size(max = 200, message = "Il titolo non può superare i 200 caratteri")
        String title,

        @Pattern(regexp = "\\d{4}", message = "L'anno deve avere 4 cifre, es. 1980")
        String datePublishing
) {
}
