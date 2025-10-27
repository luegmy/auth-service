package com.gage.security.service.impl;

import com.gage.security.controller.dto.AuthRequest;
import com.gage.security.controller.dto.AuthResponse;
import com.gage.security.dto.UserRequest;
import com.gage.security.exception.CustomAuthException;
import com.gage.security.persistence.entity.RoleEntity;
import com.gage.security.persistence.entity.UserEntity;
import com.gage.security.persistence.repository.AuthorityRepository;
import com.gage.security.persistence.repository.UserRepository;
import com.gage.security.security.JwtService;
import com.gage.security.security.UserSecurity;
import com.gage.security.service.AuthService;
import com.gage.security.util.RoleName;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtUtil;
    private final UserRepository userRepository;
    private final AuthorityRepository authorityRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse authenticate(AuthRequest req) {

        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.username(), req.password())
            );
            UserSecurity user = (UserSecurity) auth.getPrincipal();
            String token = jwtUtil.generateAccessToken(auth);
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

    @Override
    public UserEntity createUser(UserRequest userRequest) {

        UserEntity userSaved = new UserEntity(userRequest.username(), passwordEncoder.encode(userRequest.password()), getAuthorities(userRequest));
        return userRepository.save(userSaved);
    }

    private Set<RoleEntity> getAuthorities(UserRequest userRequest) {

        return authorityRepository.findAuthorityEntitiesByNameIn(this.validateRoles(userRequest));
    }

    private List<RoleName> validateRoles(UserRequest userRequest) {

        Set<String> enumRoles = Arrays.stream(RoleName.values())
                .map(Enum::name)
                .collect(Collectors.toSet());

        List<String> requestRoles = userRequest.roleRequest().roleListName();

        Set<String> invalidRoles = requestRoles.stream()
                .filter(role -> !enumRoles.contains(role.toUpperCase()))
                .collect(Collectors.toSet());

        if (!invalidRoles.isEmpty()) {
            throw new IllegalArgumentException("The roles specified does not exist: " + String.join(", ", invalidRoles));
        }

        return requestRoles.stream()
                .map(String::toUpperCase)
                .map(RoleName::valueOf)
                .toList();
    }
}
