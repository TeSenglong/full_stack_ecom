package com.example.backend.service;

import com.example.backend.exception.StorageUnavailableException;
import org.springframework.web.multipart.MultipartFile;

// Class: manages unavailable category image storage behavior
public final class UnavailableCategoryImageStorage implements CategoryImageStorage {

    @Override
    // Method: handles upload
    public StoredCategoryImage upload(MultipartFile file) {
        throw new StorageUnavailableException("Category image storage is not configured");
    }

    @Override
    // Method: handles delete
    public void delete(String objectKey) {
        throw new StorageUnavailableException("Category image storage is not configured");
    }
}
