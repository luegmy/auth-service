package com.gage.security.service;

import com.gage.security.dto.AuthRequest;
import com.gage.security.dto.AuthResponse;
import com.gage.security.dto.RoleRequest;
import com.gage.security.dto.UserRequest;
import com.gage.security.exception.NoFoundUserException;
import com.gage.security.persistence.entity.AuthorityEntity;
import com.gage.security.persistence.entity.PermissionEntity;
import com.gage.security.persistence.entity.UserEntity;
import com.gage.security.persistence.repository.AuthorityRepository;
import com.gage.security.persistence.repository.UserRepository;
import com.gage.security.util.JwtUtils;
import com.gage.security.util.RoleEnum;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserDetailsServiceTest {

    @Mock
    UserRepository userRepository;

    @Mock
    AuthorityRepository authorityRepository;

    @Mock
    PasswordEncoder passwordEncoder;

    @Mock
    JwtUtils jwtUtils;

    @InjectMocks
    UserDetailsServiceImpl userDetailsService;

    @Test
    void findUserByUserName_WhenUserExists_ThenShouldReturnUser() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(new UserEntity()));

        userDetailsService.loadUserByUsername("testUser");

        verify(userRepository, times(1)).findByUsername(anyString());
    }

    @Test
    void loginUser_WhenCredentialsValid_ThenShouldAuthenticate() {

        AuthRequest authRequest = new AuthRequest("testUser", "test123");

        UserEntity userEntity = new UserEntity();
        userEntity.setUsername("testUser");
        userEntity.setPassword("test123");

        PermissionEntity permission = new PermissionEntity();
        permission.setName("create");
        AuthorityEntity authority = new AuthorityEntity();
        authority.setName(RoleEnum.USER);
        authority.setPermissions(Set.of(permission));
        userEntity.setAuthorities(Set.of(authority));

        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(userEntity));
        when(passwordEncoder.matches(authRequest.password(), userEntity.getPassword())).thenReturn(true);
        when(jwtUtils.generateAccessToken(any())).thenReturn("mocked-jwt-token");

        AuthResponse response = userDetailsService.loginUser(authRequest);

        assertEquals("mocked-jwt-token",response.jwt());
        assertEquals("testUser",response.username());

    }
    @Test
    void createUser_WhenCredentialsValid_ThenShouldCreate() {

        UserRequest userRequest = new UserRequest("testUser", "test123", new RoleRequest(List.of("ADMIN")));

        UserEntity userEntity = new UserEntity();
        userEntity.setUsername("testUser");
        userEntity.setPassword("test123");

        PermissionEntity permission = new PermissionEntity();
        permission.setName("create");

        AuthorityEntity authority = new AuthorityEntity();
        authority.setName(RoleEnum.USER);
        authority.setPermissions(Set.of(permission));
        userEntity.setAuthorities(Set.of(authority));

        when(userRepository.save(any())).thenReturn(userEntity);
        when(authorityRepository.findAuthorityEntitiesByNameIn(any())).thenReturn(List.of(authority));
        when(jwtUtils.generateAccessToken(any())).thenReturn("mocked-jwt-token");

        AuthResponse response = userDetailsService.createUser(userRequest);

        assertEquals("mocked-jwt-token",response.jwt());
        assertEquals("testUser",response.username());

    }

    @Test
    void findUserByUserName_WhenUserNoExists_ThenShouldReturnException() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());

        NoFoundUserException exception = assertThrows(NoFoundUserException.class,
                () -> userDetailsService.loadUserByUsername("testUser"));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
        verify(userRepository, times(1)).findByUsername(anyString());
    }
}
