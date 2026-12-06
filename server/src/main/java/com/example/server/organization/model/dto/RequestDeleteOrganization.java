package com.example.server.organization.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RequestDeleteOrganization(
    @NotBlank @Size(min = 16, max = 16) String id
) {}
