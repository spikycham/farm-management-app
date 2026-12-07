package com.example.server.user.model.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record RequestPatchPassword(
    @NotEmpty @Size(min = 3, max = 30) String currentPassword,
    @NotEmpty @Size(min = 3, max = 30) String newPassword
) {}
