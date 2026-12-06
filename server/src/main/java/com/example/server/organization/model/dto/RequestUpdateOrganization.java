package com.example.server.organization.model.dto;

import jakarta.validation.constraints.Size;

public record RequestUpdateOrganization(
    @Size(min = 16, max = 16) String id,
    @Size(min = 3, max = 30) String name,
    @Size(min = 3, max = 30) String location) {
}
