package com.gage.security.security;

import com.gage.security.persistence.entity.AuthorityEntity;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;


@AllArgsConstructor
public class AuthoritySecurity implements GrantedAuthority {

    private final AuthorityEntity authority;

    @Override
    public String getAuthority() {
        if(authority.getName().name().equals("ADMIN")) {
            return "ROLE_".concat(authority.getName().name());
        }
        return authority.getName().name().toLowerCase();
    }
}

