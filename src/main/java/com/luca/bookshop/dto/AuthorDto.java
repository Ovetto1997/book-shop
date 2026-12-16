package com.luca.bookshop.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.NonNull;

import java.util.List;

public record AuthorDto(

        Long id,
        String name,
        List<BookDto> books

) {

}
