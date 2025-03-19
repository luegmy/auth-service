package com.gage.security.controller;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gage.security.config.SecurityConfig;
import com.gage.security.config.filter.JwtTokenFilter;
import com.gage.security.dto.AuthRequest;
import com.gage.security.dto.AuthResponse;
import com.gage.security.dto.RoleRequest;
import com.gage.security.dto.UserRequest;
import com.gage.security.service.UserDetailsServiceImpl;
import com.gage.security.util.JwtUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@Import(SecurityConfig.class)
@AutoConfigureMockMvc
class UserControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    UserDetailsServiceImpl userDetailsService;

    @MockitoBean
    JwtUtils jwtUtils;

    private final ObjectMapper objectMapper = new ObjectMapper();


    @Test
    @DisplayName("Login exitoso devuelve 200 OK")
    void shouldGenerateToken_WhenUserAuthenticate() throws Exception {
        AuthRequest authRequest = new AuthRequest("jneyra", "123");
        AuthResponse authResponse = new AuthResponse("jneyra", "User logged successfully", "mockedToken", true);

        when(userDetailsService.loginUser(any())).thenReturn(authResponse);

        mockMvc.perform(post("/auth/log-in")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(authRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("jneyra"))
                .andExpect(jsonPath("$.message").value("User logged successfully"))
                .andExpect(jsonPath("$.status").value(true));
    }

    @Test
    @DisplayName("Registro exitoso devuelve 201 CREATED")
    @WithMockUser(username = "admin", roles = "GUEST")
    void registerSuccess() throws Exception {
        UserRequest userRequest = new UserRequest("newUser", "password123", new RoleRequest(List.of("ADMIN")));
        AuthResponse authResponse = new AuthResponse("newUser", "User created successfully", "mockedToken", true);

        String secretKey = "mySecretKey";
        Algorithm algorithm = Algorithm.HMAC256(secretKey);
        String realToken = JWT.create()
                .withSubject("admin")
                .withClaim("roles", List.of("ADMIN"))
                .sign(algorithm);
        String bearerToken = "Bearer " + realToken;

        when(userDetailsService.createUser(any(UserRequest.class))).thenReturn(authResponse);

        mockMvc.perform(post("/auth/sign-up")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequest))
                        .header(HttpHeaders.AUTHORIZATION,bearerToken))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("newUser"))
                .andExpect(jsonPath("$.message").value("User created successfully"))
                .andExpect(jsonPath("$.status").value(true));
    }

    @Test
    @DisplayName("Registro falla sin autenticación")
    void registerFailsWithoutAuth() throws Exception {
        UserRequest userRequest = new UserRequest("newUser", "password123", new RoleRequest(List.of("ADMIN")));

        mockMvc.perform(post("/sign-up")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequest)))
                .andExpect(status().isForbidden());
    }

}
