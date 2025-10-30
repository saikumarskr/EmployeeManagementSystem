package com.example.ems.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.Set;

public record RegisterRequest(
        @NotEmpty String username,
        @NotEmpty String password,
        Set<String> roles // e.g., ["ROLE_USER", "ROLE_ADMIN"]
) {}