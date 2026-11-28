package com.example.backend.service;

import org.springframework.web.multipart.MultipartFile;

// Interface: defines the product image storage operations
public interface ProductImageStorage {

    // Method: handles upload
    StoredProductImage upload(MultipartFile file);

    // Method: handles delete
    void delete(String objectKey);

    // Record: groups the stored product image data
    record StoredProductImage(String url, String objectKey) {
    }
}
