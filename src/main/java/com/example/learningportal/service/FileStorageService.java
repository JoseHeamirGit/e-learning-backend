package com.example.learningportal.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;

@Service
@Slf4j
public class FileStorageService {

    private final Path rootLocation;
    private final String publicBaseUrl;

    public FileStorageService(
            @Value("${app.upload.dir}") String uploadDirectory,
            @Value("${app.public-base-url}") String publicBaseUrl) {
        this.rootLocation = Paths.get(uploadDirectory).toAbsolutePath().normalize();
        this.publicBaseUrl = publicBaseUrl.replaceAll("/+$", "");
        try {
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize storage location", e);
        }
    }

    public String saveFile(MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File must not be empty");
        }
        try {
            String originalName = Paths.get(Objects.requireNonNullElse(file.getOriginalFilename(), "upload")).getFileName().toString();
            String fileName = System.currentTimeMillis() + "_" + originalName.replaceAll("[^a-zA-Z0-9._-]", "_");
            Path destination = rootLocation.resolve(fileName).normalize().toAbsolutePath();
            if (!destination.startsWith(rootLocation)) {
                throw new IllegalArgumentException("Invalid file path");
            }
            file.transferTo(destination);
            log.info("File saved: {}", fileName);
            return publicBaseUrl + "/elearn/files/" + fileName;
        } catch (IOException e) {
            log.error("Failed to store file: {}", e.getMessage());
            throw new RuntimeException("Failed to store file", e);
        }
    }
}
