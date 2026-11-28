package com.example.backend.service;

import com.example.backend.exception.StorageUnavailableException;
import org.springframework.web.multipart.MultipartFile;

// Class: manages unavailable avatar storage behavior
public final class UnavailableAvatarStorage implements AvatarStorage {

    @Override
    // Method: handles upload
    public StoredAvatar upload(Long userId, MultipartFile file) {
        throw new StorageUnavailableException(
                "Avatar storage is not configured"
        );
    }

    @Override
    // Method: handles delete
    public void delete(String objectKey) {
        throw new StorageUnavailableException(
                "Avatar storage is not configured"
        );
    }
}
