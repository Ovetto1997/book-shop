package com.luca.bookshop.service;

import com.luca.bookshop.config.StorageProperties;
import com.luca.bookshop.exception.FileStorageException;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class StorageService {
    private final Path rootLocation;

    public StorageService(StorageProperties properties) {
        this.rootLocation = Paths.get(properties.location()).toAbsolutePath().normalize();

    }

    @PostConstruct
    public void init() {
        try {
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new FileStorageException("Impossiblie creare la cartella di upload", e);
        }
    }


    public void store(MultipartFile file, String storedName) {
        Path destination = resolveSafely(storedName);

        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);

        } catch (IOException e) {
            throw new FileStorageException("Errore durante il salvataggio.", e);
        }
    }

    public Resource loadAsresource(String storedName) {
        try {
            Resource resource = new UrlResource(resolveSafely(storedName).toUri());
            if (!resource.exists() || !resource.isReadable()) {
                throw new FileStorageException("File non leggibile: " + storedName, null);
            }
            return resource;

        } catch (IOException e) {
            throw new FileStorageException("Percorso non valido", e);
        }
    }

    public void delete(String storedName) {
        try {
            Files.deleteIfExists(resolveSafely(storedName));
        } catch (IOException e) {
            throw new FileStorageException("errore durante la cancellazione del file", e);
        }
    }


    private Path resolveSafely(String fileName) {
        Path resolved = rootLocation.resolve(fileName).normalize();
        if (!resolved.startsWith(rootLocation)) {
            throw new FileStorageException("Tentativo di accesso fuori dalla cartella di upload", null);
        }
        return resolved;
    }
}
