package com.gage.security.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;

import java.util.List;

@Valid
public record RoleRequest(
        @Size(max = 3, message = "The user cannot have more than 3 roles")
        List<String> roleListName) {
    public RoleRequest(List<String> roleListName) {
        this.roleListName = List.copyOf(roleListName);
    }
}
