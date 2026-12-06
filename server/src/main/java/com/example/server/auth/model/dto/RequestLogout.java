package com.example.server.auth.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RequestLogout(
    @NotNull @Size(min = 16, max = 16) String id
) {}
