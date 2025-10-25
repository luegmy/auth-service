package com.gage.security.service.impl;

import com.gage.security.controller.dto.AuthRequest;
import com.gage.security.controller.dto.AuthResponse;
import com.gage.security.exception.CustomAuthException;
import com.gage.security.security.UserSecurity;
import com.gage.security.service.AuthService;
import com.gage.security.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    public AuthResponse authenticate(AuthRequest req) {

        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.username(), req.password())
            );
            UserSecurity user = (UserSecurity) auth.getPrincipal();
            String token = jwtUtil.generateAccessToken(user.getUsername());
            return new AuthResponse(
                    token,
                    user.getUsername(),
                    user.getAuthorities().stream()
                            .map(GrantedAuthority::getAuthority)
                            .toList()
            );

        } catch (BadCredentialsException e) {
            throw new CustomAuthException("Usuario o contraseña incorrectos", HttpStatus.UNAUTHORIZED);
        } catch (DisabledException e) {
            throw new CustomAuthException("Usuario inactivo", HttpStatus.FORBIDDEN);
        } catch (LockedException e) {
            throw new CustomAuthException("Cuenta bloqueada", HttpStatus.LOCKED);
        } catch (AccountExpiredException e) {
            throw new CustomAuthException("Cuenta expirada", HttpStatus.FORBIDDEN);
        } catch (CredentialsExpiredException e) {
            throw new CustomAuthException("La contraseña ha expirado", HttpStatus.UNAUTHORIZED);
        } catch (Exception e) {
            throw new CustomAuthException("Error inesperado de autenticación", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
