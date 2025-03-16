package com.gage.security.service;

import com.gage.security.exception.NoFoundUserException;
import com.gage.security.persistence.entity.UserEntity;
import com.gage.security.persistence.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserDetailsServiceTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserDetailsServiceImpl userDetailsService;

    @Test
    void findUserByUserName_WhenUserExists_ThenShouldReturnUser() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(new UserEntity()));

        userDetailsService.loadUserByUsername("testUser");

        verify(userRepository, times(1)).findByUsername(anyString());
    }

    @Test
    void findUserByUserName_WhenUserNoExists_ThenShouldReturnException() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());

        NoFoundUserException exception = assertThrows(NoFoundUserException.class,
                () -> userDetailsService.loadUserByUsername("testUser"));

        assertEquals(HttpStatus.NOT_FOUND,exception.getStatus());
        verify(userRepository, times(1)).findByUsername(anyString());
    }
}
