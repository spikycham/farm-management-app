package com.example.server.auth.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// TODO: rename to RequestAuthLogin
public record RequestLogin(
    @NotBlank @Email String email,
    @NotBlank @Size(min = 3, max = 30) String password
) {}
