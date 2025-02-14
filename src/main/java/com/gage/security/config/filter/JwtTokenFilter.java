package com.gage.security.config.filter;

import java.io.IOException;
import java.util.Collection;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.gage.security.util.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@AllArgsConstructor
@Component
public class JwtTokenFilter extends OncePerRequestFilter {

    private JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {

        String tokenHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (tokenHeader != null && tokenHeader.startsWith("Bearer ")) {

            String token = tokenHeader.substring(7);

            DecodedJWT decodedJWT = jwtUtils.isTokenValid(token);

            var username = jwtUtils.extractUserNameFromToken(decodedJWT);
            var authorities = jwtUtils.extractSpecificClaim(decodedJWT, "authorities");
            var grantedAuthorities = AuthorityUtils.commaSeparatedStringToAuthorityList(authorities.asString());

            Authentication authenticationToken = new UsernamePasswordAuthenticationToken(
                    username, null, grantedAuthorities);

            SecurityContextHolder.createEmptyContext().setAuthentication(authenticationToken);
        }

        filterChain.doFilter(request, response);

    }
}
