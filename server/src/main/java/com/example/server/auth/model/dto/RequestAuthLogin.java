package com.example.server.auth.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RequestAuthLogin(
    @NotBlank @Email String email,
    @NotBlank @Size(min = 3, max = 30) String password
) {}
