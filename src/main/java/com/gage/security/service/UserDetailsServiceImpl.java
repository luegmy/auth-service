package com.gage.security.service;

import com.gage.security.dto.AuthRequest;
import com.gage.security.dto.AuthResponse;
import com.gage.security.dto.UserRequest;
import com.gage.security.exception.NoFoundUserException;
import com.gage.security.persistence.entity.AuthorityEntity;
import com.gage.security.persistence.entity.UserEntity;
import com.gage.security.persistence.repository.AuthorityRepository;
import com.gage.security.persistence.repository.UserRepository;
import com.gage.security.util.ErrorCode;
import com.gage.security.util.JwtUtils;
import com.gage.security.util.RoleEnum;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Service
@AllArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
    private AuthorityRepository authorityRepository;
    private PasswordEncoder passwordEncoder;
    private JwtUtils jwtUtils;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NoFoundUserException(ErrorCode.USER_NOT_FOUND));
    }

    public AuthResponse loginUser(AuthRequest authRequest) {
        String username = authRequest.username();
        String password = authRequest.password();

        Authentication authentication = this.authenticateLogin(username, password);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String accessToken = jwtUtils.generateAccessToken(authentication);

        return new AuthResponse(username, "User loged succesfully", accessToken, true);
    }

    public AuthResponse createUser(UserRequest userRequest) {

        String username = userRequest.username();
        String password = userRequest.password();

        UserEntity userSaved = userRepository.save(
                new UserEntity(username, passwordEncoder.encode(password), this.getAuthorities(userRequest)));

        Authentication authentication = this.authenticateCreate(userSaved);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String accessToken = jwtUtils.generateAccessToken(authentication);

        return new AuthResponse(username, "User created successfully", accessToken, true);
    }

    private Authentication authenticateLogin(String username, String password) {
        UserDetails userDetails = this.loadUserByUsername(username);

        if (userDetails == null) {
            throw new BadCredentialsException("Invalid username or password");
        }

        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("Incorrect Password");
        }

        return new UsernamePasswordAuthenticationToken(username, userDetails.getPassword(), userDetails.getAuthorities());
    }

    private Authentication authenticateCreate(UserEntity userSaved) {
        return new UsernamePasswordAuthenticationToken(userSaved.getUsername(), null, userSaved.getAuthorities());
    }

    private Set<AuthorityEntity> getAuthorities(UserRequest userRequest) {

        List<RoleEnum> rolesRequest = userRequest.roles().roleListName().stream()
                .map(RoleEnum::valueOf)
                .toList();

        Set<AuthorityEntity> authorities = new HashSet<>(authorityRepository.findAuthorityEntitiesByNameIn(rolesRequest));

        if (authorities.isEmpty()) {
            throw new IllegalArgumentException("The roles specified does not exist.");
        }
        return authorities;
    }

}
