package com.example.backend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "app.security.jwt")
// Record: groups the jwt properties data
public record JwtProperties(
        String secret,
        String issuer,
        String audience,
        Duration accessTokenTtl
) {
}