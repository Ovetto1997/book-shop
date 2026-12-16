package com.luca.bookshop.repository;

import com.luca.bookshop.model.FileMetadata;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileMetadataDao extends JpaRepository<FileMetadata, Long> {
}
