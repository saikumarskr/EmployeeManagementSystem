package com.example.ems.dto;

import jakarta.validation.constraints.NotEmpty;

// Using a Java Record for a concise, immutable DTO
public record AuthRequest(
        @NotEmpty String username,
        @NotEmpty String password
) {}