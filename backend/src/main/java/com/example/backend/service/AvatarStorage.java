package com.example.backend.service;

import org.springframework.web.multipart.MultipartFile;

// Interface: defines the avatar storage operations
public interface AvatarStorage {

    // Method: handles upload
    StoredAvatar upload(Long userId, MultipartFile file);

    // Method: handles delete
    void delete(String objectKey);

    // Record: groups the stored avatar data
    record StoredAvatar(String url, String objectKey) {
    }
}
