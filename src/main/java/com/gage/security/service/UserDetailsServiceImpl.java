package com.gage.security.service;

import com.gage.security.dto.AuthRequest;
import com.gage.security.dto.AuthResponse;
import com.gage.security.dto.UserRequest;
import com.gage.security.persistence.entity.AuthorityEntity;
import com.gage.security.persistence.entity.PermissionEntity;
import com.gage.security.persistence.entity.UserEntity;
import com.gage.security.persistence.repository.AuthorityRepository;
import com.gage.security.persistence.repository.PermissionRepository;
import com.gage.security.security.UserSecurity;
import com.gage.security.persistence.repository.UserRepository;
import com.gage.security.util.AuthorityName;
import com.gage.security.util.JwtUtils;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private UserRepository userRepository;
    private AuthorityRepository authorityRepository;
    private PermissionRepository permissionRepository;
    private PasswordEncoder passwordEncoder;
    private JwtUtils jwtUtils;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var userEntity = userRepository.findByUsername(username);

        if (userEntity.isPresent()) {
            return new UserSecurity(userEntity.get());
        }

        throw new UsernameNotFoundException("The user was not found");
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
                new UserEntity(username, passwordEncoder.encode(password), getAuthorities(userRequest)));

        Authentication authentication = this.authenticateCreate(userSaved);

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String accessToken = jwtUtils.generateAccessToken(authentication);

        return new AuthResponse(username, "User created successfully", accessToken, true);
    }

    private static List<SimpleGrantedAuthority> getSimpleGrantedAuthorities(UserEntity userSaved) {
        List<SimpleGrantedAuthority> grantedAuthorities = new ArrayList<>();

        userSaved.getAuthorities()
                .forEach(role -> grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_".concat(String.valueOf(role.getName())))));

        userSaved.getAuthorities().stream()
                .flatMap(role -> role.getPermissions().stream())
                .forEach(permission -> grantedAuthorities.add(new SimpleGrantedAuthority(permission.getName())));

        return grantedAuthorities;
    }

    private Set<AuthorityEntity> getAuthorities(UserRequest userRequest) {

        List<AuthorityName> rolesRequest = userRequest.roleRequest().roleListName()
                .stream().map(AuthorityName::valueOf)
                .collect(Collectors.toList());

        Set<AuthorityEntity> authorities = new HashSet<>(authorityRepository.findAuthorityEntitiesByNameIn(rolesRequest));

        if (authorities.isEmpty()) {
            throw new IllegalArgumentException("The roles specified does not exist.");
        }
        return authorities;
    }

    private Authentication authenticateLogin(String username, String password) {
        UserDetails userDetails = this.loadUserByUsername(username);

        if (userDetails == null) {
            throw new BadCredentialsException("Invalid username or password");
        }

        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("Incorrect Password");
        }

        return new UsernamePasswordAuthenticationToken(username, password, userDetails.getAuthorities());
    }

    private Authentication authenticateCreate(UserEntity userSaved) {
        return new UsernamePasswordAuthenticationToken(userSaved.getUsername(), null, getSimpleGrantedAuthorities(userSaved));
    }


}
