package com.luca.bookshop.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record AuthorRequest(
        @NotBlank(message = "Il nome dell'autore è obbligatorio")
        @Size(max = 30, message = "Il nome non può superare 30 caratteri")
        String name,

        @NotNull(message = "La lista dei libri è obbligatoria")
        List<@Valid BookRequest> books
) {
}
