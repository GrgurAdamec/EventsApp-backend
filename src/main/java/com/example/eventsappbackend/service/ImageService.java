// ImageService.java
package com.example.eventsappbackend.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class ImageService {

    @Value("${app.upload.dir:uploads/images}")
    private String uploadDir;

    private Path uploadPath;

    private final List<String> allowedExtensions = Arrays.asList("jpg", "jpeg", "png", "gif", "webp");
    private final long maxFileSize = 5 * 1024 * 1024; // 5MB

    @PostConstruct
    public void init() {
        try {
            uploadPath = Paths.get(uploadDir);
            Files.createDirectories(uploadPath);
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory!", e);
        }
    }

    public Map<String, String> saveImage(MultipartFile file) throws IOException {
        validateImage(file);

        String originalFilename = file.getOriginalFilename();
        String extension = getFileExtension(originalFilename);
        String filename = "event_" + System.currentTimeMillis() + "_" +
                UUID.randomUUID().toString().substring(0, 8) + "." + extension;

        Path targetLocation = uploadPath.resolve(filename);
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        Map<String, String> result = new HashMap<>();
        result.put("filename", filename);
        result.put("imagePath", filename);

        return result;
    }

    public Resource loadImage(String filename) throws IOException {
        Path filePath = uploadPath.resolve(filename).normalize();
        Resource resource = new UrlResource(filePath.toUri());

        if (resource.exists() && resource.isReadable()) {
            return resource;
        } else {
            throw new IOException("File not found: " + filename);
        }
    }

    public void deleteImage(String filename) throws IOException {
        Path filePath = uploadPath.resolve(filename).normalize();
        Files.deleteIfExists(filePath);
    }

    public String getContentType(String filename) {
        String extension = getFileExtension(filename).toLowerCase();
        switch (extension) {
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            case "webp":
                return "image/webp";
            default:
                return "application/octet-stream";
        }
    }

    private void validateImage(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IOException("File is empty");
        }

        if (file.getSize() > maxFileSize) {
            throw new IOException("File size exceeds maximum limit of 5MB");
        }

        String filename = file.getOriginalFilename();
        if (filename == null || filename.isEmpty()) {
            throw new IOException("Invalid filename");
        }

        String extension = getFileExtension(filename);
        if (!allowedExtensions.contains(extension.toLowerCase())) {
            throw new IOException("File type not allowed. Allowed types: " + allowedExtensions);
        }
    }

    private String getFileExtension(String filename) {
        if (filename == null || filename.isEmpty()) {
            return "";
        }
        int lastDotIndex = filename.lastIndexOf('.');
        return lastDotIndex > 0 ? filename.substring(lastDotIndex + 1) : "";
    }
}