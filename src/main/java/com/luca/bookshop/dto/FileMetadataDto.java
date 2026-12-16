package com.luca.bookshop.dto;

import java.time.Instant;

public record FileMetadataDto(
        Long id,
        String originalName,
        String contentType,
        Long size,
        Instant uploadedAt
) {

}
