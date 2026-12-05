package com.example.server.user.model.dto;

import com.example.server.user.model.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RequestUpdateUser(
    @NotNull @NotBlank @Size (min = 16, max = 16) String id,
    @Size (min = 16, max = 16) String organizationId,
    @Email String email,
    @Size(min = 3, max = 30) String password,
    @Size(min = 3, max = 30) String name,
    UserRole role
) {}
