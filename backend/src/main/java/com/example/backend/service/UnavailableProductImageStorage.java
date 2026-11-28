package com.example.backend.service;

import com.example.backend.exception.StorageUnavailableException;
import org.springframework.web.multipart.MultipartFile;

// Class: manages unavailable product image storage behavior
public final class UnavailableProductImageStorage implements ProductImageStorage {

    @Override
    // Method: handles upload
    public StoredProductImage upload(MultipartFile file) {
        throw new StorageUnavailableException("Product image storage is not configured");
    }

    @Override
    // Method: handles delete
    public void delete(String objectKey) {
        throw new StorageUnavailableException("Product image storage is not configured");
    }
}
