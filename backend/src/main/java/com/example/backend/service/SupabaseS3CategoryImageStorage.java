package com.example.backend.service;

import com.example.backend.config.CategoryImageStorageProperties;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.S3Client;

// Class: manages supabase s3 category image storage behavior
public final class SupabaseS3CategoryImageStorage implements CategoryImageStorage {

    private final S3ImageObjectStorage storage;

    // Constructor: creates supabase s3 category image storage and initializes its data
    public SupabaseS3CategoryImageStorage(
            S3Client s3Client,
            CategoryImageStorageProperties properties
    ) {
        this.storage = new S3ImageObjectStorage(s3Client, properties, "Category image");
    }

    @Override
    // Method: handles upload
    public StoredCategoryImage upload(MultipartFile file) {
        S3ImageObjectStorage.StoredObject stored = storage.upload(file, "categories/category-");
        return new StoredCategoryImage(stored.url(), stored.objectKey());
    }

    @Override
    // Method: handles delete
    public void delete(String objectKey) {
        storage.delete(objectKey);
    }
}
