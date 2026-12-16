package com.luca.bookshop.dto;


import org.springframework.core.io.Resource;

public record FileDownload(
        Resource resource, String originalName, String contentType
) {
}
