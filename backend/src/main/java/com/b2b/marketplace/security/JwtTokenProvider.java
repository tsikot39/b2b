package com.b2b.marketplace.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Base64;

/**
 * Simple JWT Token Provider (basic implementation for development)
 */
@Component
public class JwtTokenProvider {

    @Value("${app.jwt.secret:mySecretKey}")
    private String jwtSecret;

    @Value("${app.jwt.expiration:86400000}") // 24 hours in milliseconds
    private Long jwtExpiration;

    /**
     * Generate JWT token from email (simplified version)
     */
    public String generateTokenFromEmail(String email) {
        // For now, just return a base64 encoded token with email and expiration
        // In production, use a proper JWT library
        String payload = email + ":" + (System.currentTimeMillis() + jwtExpiration);
        return Base64.getEncoder().encodeToString(payload.getBytes());
    }

    /**
     * Get email from JWT token (simplified version)
     */
    public String getEmailFromToken(String token) {
        try {
            String decoded = new String(Base64.getDecoder().decode(token));
            String[] parts = decoded.split(":");
            if (parts.length >= 2) {
                // Check if token is expired
                long expiration = Long.parseLong(parts[1]);
                if (System.currentTimeMillis() > expiration) {
                    throw new RuntimeException("Token expired");
                }
                return parts[0];
            }
        } catch (Exception e) {
            throw new RuntimeException("Invalid token");
        }
        throw new RuntimeException("Invalid token format");
    }

    /**
     * Validate JWT token (simplified version)
     */
    public boolean validateToken(String token) {
        try {
            getEmailFromToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
