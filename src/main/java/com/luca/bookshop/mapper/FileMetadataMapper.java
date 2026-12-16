package com.luca.bookshop.mapper;

import com.luca.bookshop.dto.FileMetadataDto;
import com.luca.bookshop.model.FileMetadata;
import org.mapstruct.Mapper;

import java.io.File;

@Mapper(componentModel = "spring")
public interface FileMetadataMapper {
    FileMetadataDto toDto(FileMetadata metadata);
}
