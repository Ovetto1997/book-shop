package com.luca.bookshop.repository;

import com.luca.bookshop.model.Book;
import io.micrometer.observation.ObservationFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookDao extends JpaRepository<Book, Integer> {

    Page<Book> findByDatePublishingAndAuthorIgnoreCase(String datePublishing, String author, Pageable pageable);

    Page<Book> findByAuthorId(Long id, Pageable pageable);
}
