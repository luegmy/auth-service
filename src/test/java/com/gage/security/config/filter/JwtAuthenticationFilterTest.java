package com.gage.security.config.filter;

import com.gage.security.exception.AuthenticationServiceException;
import com.gage.security.persistence.entity.AuthorityEntity;
import com.gage.security.persistence.entity.PermissionEntity;
import com.gage.security.persistence.entity.UserEntity;
import com.gage.security.util.JwtUtils;
import com.gage.security.util.RoleEnum;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import java.io.IOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JwtAuthenticationFilterTest {

    @Mock
    JwtUtils jwtUtils;

    @Mock
    AuthenticationManager authenticationManager;

    @InjectMocks
    JwtAuthenticationFilter authenticationFilter;

    @BeforeEach
    void setUp() {
        authenticationFilter.setAuthenticationManager(authenticationManager);
    }

    @Test
    void attemptAuthentication_WhenCredentialsValid_ThenShouldAuthenticate() {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setMethod("POST");
        request.setContentType("application/json");
        request.setRequestURI("/login");
        request.setContent("{\"username\":\"testUser\", \"password\":\"user123\"}".getBytes());

        MockHttpServletResponse response = new MockHttpServletResponse();

        when(authenticationManager.authenticate(any())).thenReturn(new UsernamePasswordAuthenticationToken("testUser", "user123"));

        Authentication authentication = authenticationFilter.attemptAuthentication(request, response);

        assertEquals("testUser", authentication.getPrincipal());
        assertEquals("user123", authentication.getCredentials());
    }

    @Test
    void successfulAuthentication_WhenAuthenticationValid_ThenShouldCreateToken() throws ServletException, IOException {

        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        MockFilterChain filterChain = new MockFilterChain();

        UserEntity userEntity = new UserEntity();
        userEntity.setUsername("testUser");
        userEntity.setPassword("user123");

        Authentication auth = new UsernamePasswordAuthenticationToken(userEntity, userEntity.getPassword());

        when(jwtUtils.generateAccessToken(userEntity)).thenReturn("mocked-jwt-token");

        authenticationFilter.successfulAuthentication(request,response,filterChain,auth);

        assertEquals("mocked-jwt-token", response.getHeader("Authorization"));
        String responseBody = response.getContentAsString();
        System.out.println("Response JSON: " + responseBody);
        assertTrue(responseBody.contains("\"Token\":\"mocked-jwt-token\""));
        assertTrue(responseBody.contains("\"Message\":\"Authentication ok\""));
        assertTrue(responseBody.contains("\"UserName\":\"testUser\""));
    }

    @Test
    void attemptAuthentication_WhenCredentialsInvalid_ThenShouldException() {

        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();

        AuthenticationServiceException exception=assertThrows(AuthenticationServiceException.class,()->
                authenticationFilter.attemptAuthentication(request, response));

        assertEquals("SS.02.01", exception.getCode());
    }
}
