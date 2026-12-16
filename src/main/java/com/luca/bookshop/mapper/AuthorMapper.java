package com.luca.bookshop.mapper;

import com.luca.bookshop.dto.AuthorDto;
import com.luca.bookshop.dto.AuthorRequest;
import com.luca.bookshop.dto.BookDto;
import com.luca.bookshop.model.Author;
import com.luca.bookshop.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = BookMapper.class)
public interface AuthorMapper {

    AuthorDto toDto(Author author);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "books", ignore = true)
    Author toEntity(AuthorRequest authorRequest);
}
