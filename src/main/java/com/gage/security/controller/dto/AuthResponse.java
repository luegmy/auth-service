package com.gage.security.controller.dto;

import java.util.List;

public record AuthResponse(
        String accessToken, String tokenType, String username,
        List<String> authorities
) {
    public AuthResponse(String token, String username, List<String> authorities) {
        this(token, "Bearer", username, authorities);
    }
}
