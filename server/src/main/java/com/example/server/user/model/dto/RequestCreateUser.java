package com.example.server.user.model.dto;

import com.example.server.user.model.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RequestCreateUser(
    @NotNull @NotBlank @Size(min = 16, max = 16) String organizationId,
    @NotNull @NotBlank @Email String email,
    @NotNull @NotBlank @Size(min = 3, max = 30) String password,
    @NotNull @NotBlank @Size(min = 3, max = 30) String name,
    @NotNull UserRole role) {
}
