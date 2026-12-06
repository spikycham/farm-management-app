package com.example.server.organization.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RequestCreateOrganization(
    @NotBlank @Size(min = 3, max = 30) String name,
    @NotBlank @Size(min = 3, max = 30) String location) {
}
