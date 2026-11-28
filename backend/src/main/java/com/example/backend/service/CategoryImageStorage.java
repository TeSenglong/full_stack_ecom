package com.example.backend.service;

import org.springframework.web.multipart.MultipartFile;

// Interface: defines the category image storage operations
public interface CategoryImageStorage {

    // Method: handles upload
    StoredCategoryImage upload(MultipartFile file);

    // Method: handles delete
    void delete(String objectKey);

    // Record: groups the stored category image data
    record StoredCategoryImage(String url, String objectKey) {
    }
}
