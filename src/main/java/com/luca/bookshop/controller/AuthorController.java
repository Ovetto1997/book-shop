package com.luca.bookshop.controller;

import com.luca.bookshop.dto.AuthorDto;
import com.luca.bookshop.dto.AuthorRequest;
import com.luca.bookshop.dto.BookDto;
import com.luca.bookshop.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorDto> getAuthorById(@PathVariable Long id) {
        return ResponseEntity.ok(authorService.getAuthorById(id));
    }

    @PostMapping
    public ResponseEntity<AuthorDto> addAuthorsBooks(@Valid @RequestBody AuthorRequest authorRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authorService.addAuthorWithBooks(authorRequest));
    }

    @GetMapping("/{id}/books")
    public ResponseEntity<PagedModel<BookDto>> findBooksByAuthorId(@PathVariable Long id, Pageable pageable) {
        return ResponseEntity.ok(new PagedModel<>(authorService.getBooksByAuthorId(id, pageable)));
    }


}
