package com.luca.bookshop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        Long id,

        @NotBlank(message = "Nome utente obbligatorio")
        @Size(max = 20, message = "Il nome non puo superare i 20 caratteri")
        String username,

        @NotBlank(message = "Password obbligatoria")
        @Size(max = 20, message = "Massimo 20 caratteri oer la password")
        String password

) {


}
