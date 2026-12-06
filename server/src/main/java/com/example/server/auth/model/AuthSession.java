package com.example.server.auth.model;

import java.time.Instant;

public class AuthSession {
    private String id;
    private String userId;
    private Instant createdAt;
    private Instant expiredAt;

    public AuthSession(String id, String userId, Instant createdAt, Instant expiredAt) {
        this.id = id;
        this.userId = userId;
        this.createdAt = createdAt;
        this.expiredAt = expiredAt;
    }

    public String getId() {
        return id;
    }
    public String getUserId() {
        return userId;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
    public Instant getExpiredAt() {
        return expiredAt;
    }
}
