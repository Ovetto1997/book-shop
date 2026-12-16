package com.luca.bookshop.service;

import com.luca.bookshop.dto.AuthorDto;
import com.luca.bookshop.dto.AuthorRequest;
import com.luca.bookshop.dto.BookDto;
import com.luca.bookshop.exception.ResourceNotFoundException;
import com.luca.bookshop.mapper.AuthorMapper;
import com.luca.bookshop.mapper.BookMapper;
import com.luca.bookshop.model.Author;
import com.luca.bookshop.repository.AuthorDao;
import com.luca.bookshop.repository.BookDao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthorService {

    private final AuthorDao authorDao;
    private final AuthorMapper authorMapper;
    private final BookMapper bookMapper;
    private final BookDao bookDao;

    public AuthorService(AuthorDao authorDao, AuthorMapper authorMapper,
                         BookMapper bookMapper, BookDao bookDao) {
        this.authorDao = authorDao;
        this.authorMapper = authorMapper;
        this.bookDao = bookDao;
        this.bookMapper = bookMapper;
    }

    @Transactional(readOnly = true)
    public AuthorDto getAuthorById(Long id) {
        return authorMapper.toDto(findAuthorOrThrow(id));
    }

    @Transactional
    public AuthorDto addAuthorWithBooks(AuthorRequest authorRequest) {
        Author author = authorMapper.toEntity(authorRequest);
        authorRequest.books().forEach(bookRequest -> author.addBook(bookMapper.toEntity(bookRequest)));
        return authorMapper.toDto(authorDao.save(author));
    }

    @Transactional(readOnly = true)
    public Page<BookDto> getBooksByAuthorId(Long id, Pageable pageable) {
        findAuthorOrThrow(id);
        return bookDao.findByAuthorId(id, pageable).map(bookMapper::toDto);
    }

    private Author findAuthorOrThrow(Long id) {
        return authorDao.findById(id).orElseThrow(() -> new ResourceNotFoundException("autore", id));
    }
}
