package com.gage.security.service;

import com.gage.security.controller.dto.AuthRequest;
import com.gage.security.controller.dto.AuthResponse;
import com.gage.security.dto.UserRequest;
import com.gage.security.persistence.entity.UserEntity;

public interface AuthService {

    AuthResponse authenticate(AuthRequest req);
    UserEntity createUser(UserRequest userRequest);
}
