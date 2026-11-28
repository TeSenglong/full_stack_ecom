package com.example.backend.config;

import org.springframework.util.unit.DataSize;

// Interface: defines the s3 image storage properties operations
public interface S3ImageStorageProperties {

    // Method: handles endpoint
    String endpoint();

    // Method: handles region
    String region();

    // Method: handles access key
    String accessKey();

    // Method: handles secret key
    String secretKey();

    // Method: handles bucket
    String bucket();

    // Method: handles public base url
    String publicBaseUrl();

    // Method: handles max file size
    DataSize maxFileSize();
}
