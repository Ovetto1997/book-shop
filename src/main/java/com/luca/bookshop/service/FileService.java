package com.luca.bookshop.service;


import com.luca.bookshop.dto.FileDownload;
import com.luca.bookshop.dto.FileMetadataDto;
import com.luca.bookshop.exception.InvalidFileException;
import com.luca.bookshop.exception.ResourceNotFoundException;
import com.luca.bookshop.mapper.FileMetadataMapper;
import com.luca.bookshop.model.FileMetadata;
import com.luca.bookshop.repository.FileMetadataDao;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
import java.util.UUID;


@Service
public class FileService {

    private static final Map<String, String> ALLOWED_TYPES = Map.of(
            "application/pdf", ".pdf",
            "image/png", ".png",
            "image/jpeg", ".jpg",
            "image/gif", ".gif",
            "image/wedp", ".webp"
    );
    private final FileMetadataDao fileMetadataDao;
    private final StorageService storageService;
    private final FileMetadataMapper fileMetadataMapper;

    public FileService(FileMetadataDao fileMetadataDao,
                       StorageService storageService,
                       FileMetadataMapper fileMetadataMapper) {
        this.fileMetadataDao = fileMetadataDao;
        this.storageService = storageService;
        this.fileMetadataMapper = fileMetadataMapper;
    }

    private String validate(MultipartFile file) {

        if (file.isEmpty()) {
            throw new InvalidFileException("Il file è vuoto");
        }
        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_TYPES.containsKey(contentType)) {
            throw new InvalidFileException("Tipo di file non consentito: "
                    + contentType + ". Ammessi: PDF, PNG, JPG, GIF, WEBP");
        }
        return contentType;
    }

    @Transactional
    public FileMetadataDto upload(MultipartFile file) {
        String contentType = validate(file);
        String storedName = UUID.randomUUID() + ALLOWED_TYPES.get(contentType);
        String originalName = StringUtils.cleanPath(
                file.getOriginalFilename() != null ? file.getOriginalFilename() : "senza-nome"
        );
        storageService.store(file, storedName);

        try {
            FileMetadata metadata = new FileMetadata();
            metadata.setOriginalName(originalName);
            metadata.setStoredName(storedName);
            metadata.setContentType(contentType);
            metadata.setSize(file.getSize());
            return fileMetadataMapper.toDto(fileMetadataDao.saveAndFlush(metadata));
        } catch (RuntimeException e) {
            storageService.delete(storedName);
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public FileMetadataDto getMetadata(Long id) {
        return fileMetadataMapper.toDto(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public FileDownload download(Long id) {
        FileMetadata metadata = findOrThrow(id);
        Resource resource = storageService.loadAsresource(metadata.getStoredName());
        return new FileDownload(resource, metadata.getOriginalName(), metadata.getContentType());
    }

    private FileMetadata findOrThrow(Long id) {
        return fileMetadataDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("File", id));
    }


}
