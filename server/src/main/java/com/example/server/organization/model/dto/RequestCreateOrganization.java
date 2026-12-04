package com.example.server.organization.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RequestCreateOrganization(
                @NotNull @NotBlank @Size(min = 3, max = 30) String name,
                @NotNull @NotBlank @Size(min = 3, max = 30) String location) {
}
