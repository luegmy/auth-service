package com.gage.security.config.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gage.security.exception.AuthenticationServiceException;
import com.gage.security.persistence.entity.UserEntity;
import com.gage.security.util.ErrorCode;
import com.gage.security.util.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;


@AllArgsConstructor
public class JwtAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    private final JwtUtils jwtUtils;

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request,
                                                HttpServletResponse response) throws AuthenticationException {

        return Optional.ofNullable(request)
                .flatMap(this::parseUser)
                .map(user -> new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()))
                .map(authentication -> getAuthenticationManager().authenticate(authentication))
                .orElseThrow(() -> new AuthenticationServiceException(ErrorCode.AUTHENTICATION_INVALID));

    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request,
                                            HttpServletResponse response,
                                            FilterChain chain,
                                            Authentication authResult) throws IOException, ServletException {

        UserEntity user = (UserEntity) authResult.getPrincipal();
        String token = jwtUtils.generateAccessToken(user);

        response.addHeader("Authorization", token);
        response.setStatus(HttpStatus.OK.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        var httpResponse = Map.of(
                "Token", token,
                "Message", "Authentication ok",
                "UserName", user.getUsername()
        );

        response.getWriter().write(new ObjectMapper().writeValueAsString(httpResponse));
        response.getWriter().flush();

        super.successfulAuthentication(request, response, chain, authResult);
    }

    private Optional<UserEntity> parseUser(HttpServletRequest request) {
        try {
            return Optional.of(new ObjectMapper().readValue(request.getInputStream(), UserEntity.class));
        } catch (IOException e) {
            return Optional.empty();
        }
    }
}
