package com.gage.security.service;

import com.gage.security.controller.dto.AuthRequest;
import com.gage.security.controller.dto.AuthResponse;

public interface AuthService {

    AuthResponse authenticate(AuthRequest req);
}
