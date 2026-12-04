package com.example.server.organization.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RequestUpdateOrganization(
                @NotNull @NotBlank @Size(min = 16, max = 16) String id,
                @NotBlank @Size(min = 3, max = 30) String name,
                @NotBlank @Size(min = 3, max = 30) String location) {
}
