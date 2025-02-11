package com.gage.security.security;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class SecurityService {

    public boolean canUpdate(String param, Authentication authentication) {
        return authentication.getName().equals(param) &&
                authentication.getAuthorities().stream()
                        .anyMatch(auth -> auth.getAuthority().equals("update"));
    }
}
