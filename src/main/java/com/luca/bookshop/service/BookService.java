package com.luca.bookshop.service;

import com.luca.bookshop.dto.BookDto;
import com.luca.bookshop.exception.BookValidationException;
import com.luca.bookshop.exception.ResourceNotFoundException;
import com.luca.bookshop.mapper.BookMapper;
import com.luca.bookshop.model.Book;
import com.luca.bookshop.repository.BookDao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookMapper bookMapper;
    private final BookDao bookDao;

    public BookService(BookDao bookDao, BookMapper bookMapper) {
        this.bookDao = bookDao;
        this.bookMapper = bookMapper;
    }

    public List<BookDto> getAllBooks() {

        return bookMapper.toDtoList(bookDao.findAll());
    }

    public BookDto getBookById(Integer idBook) {

        return bookMapper.toDto(findBookOrThrow(idBook));
    }

    public BookDto addBook(BookDto bookDto) {
        validateYear(bookDto.datePublishing());
        return bookMapper.toDto(bookDao.save(bookMapper.toEntity(bookDto)));

    }

    public Page<BookDto> getBookByYearAndAuthor(String datePublishing, String author, Pageable pageable) {

        Page<Book> books = bookDao.findByDatePublishingAndAuthorIgnoreCase(datePublishing, author, pageable);
        return books.map(bookMapper::toDto);
    }

    public BookDto updateBook(Integer id, BookDto bookDto) {
        Book book = findBookOrThrow(id);
        validateYear(bookDto.datePublishing());
        bookMapper.updateEntity(bookDto, book);
        return bookMapper.toDto(bookDao.save(book));

    }

    public void deleteBook(Integer id) {
        if (!bookDao.existsById(id)) {
            throw new ResourceNotFoundException("Libro", id);
        } else {
            bookDao.deleteById(id);

        }
    }

    private Book findBookOrThrow(Integer idBook) {
        return bookDao.findById(idBook).orElseThrow(() -> new ResourceNotFoundException("libro", idBook));
    }

    private void validateYear(String year) {
        if (year != null && Integer.parseInt(year) > java.time.Year.now().getValue()) {
            throw new BookValidationException("Anno di pubblicazione errato nel futuro");
        }
    }

}
