package com.ooad.ecommerce.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.UUID;

@Service
public class ImageStorageService {

    private final Path productUploadDir;

    public ImageStorageService(@Value("${app.upload.dir:uploads}") String uploadDir) throws IOException {
        this.productUploadDir = Paths.get(uploadDir, "products").toAbsolutePath().normalize();
        Files.createDirectories(this.productUploadDir);
    }

    public String storeProductImage(MultipartFile imageFile) {
        if (imageFile == null || imageFile.isEmpty()) {
            return null;
        }

        String extension = getExtension(imageFile.getOriginalFilename());
        String fileName = UUID.randomUUID() + extension;
        Path targetPath = productUploadDir.resolve(fileName).normalize();

        try {
            Files.copy(imageFile.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Failed to store image.", e);
        }

        return "/uploads/products/" + fileName;
    }

    private String getExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return ".png";
        }
        String ext = fileName.substring(fileName.lastIndexOf('.') + 1)
                .replaceAll("[^A-Za-z0-9]", "")
                .toLowerCase(Locale.ROOT);
        if (ext.isBlank()) {
            return ".png";
        }
        return "." + ext;
    }
}