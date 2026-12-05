package com.example.server.user.model.dto;

import java.time.Instant;

import com.example.server.user.model.UserRole;

public record ResponseUser(
        String id,
        String organizationId,
        String email,
        String name,
        UserRole role,
        Instant createdAt) {
}
