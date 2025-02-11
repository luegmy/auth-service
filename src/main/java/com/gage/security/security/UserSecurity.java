package com.gage.security.security;

import com.gage.security.persistence.entity.AuthorityEntity;
import com.gage.security.persistence.entity.PermissionEntity;
import com.gage.security.persistence.entity.UserEntity;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Stream;

@AllArgsConstructor
public class UserSecurity implements UserDetails {

    private final UserEntity user;

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Stream.concat(
                user.getAuthorities().stream().map(
                        authority -> new SimpleGrantedAuthority("ROLE_".concat(String.valueOf(authority.getName())))),
                user.getAuthorities().stream().flatMap(
                        authority -> authority.getPermissions().stream().map(
                                permission -> new SimpleGrantedAuthority(permission.getName())))
        ).toList();
    }


    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
