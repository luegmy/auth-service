package com.gage.security.controller.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank String username,
        @NotBlank String password,
        @Valid RoleRequest roleRequest
) {
}
