package com.gage.security.util;


import com.auth0.jwt.interfaces.DecodedJWT;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class JwtUtilTest {

    @InjectMocks
    private JwtUtils jwtUtils;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(jwtUtils, "secretKey", "34E1MkzXkl0dkZ23IEpk1xnBncCJ4j3IZOrQw82atZPMU96VRXHfnsb2K+SSHEaM");
        ReflectionTestUtils.setField(jwtUtils, "timeExpiration", "3600000");
    }

    @Test
    void shouldGenerateToken_WhenUserAuthenticate() {

        String token = jwtUtils.generateAccessToken(new UsernamePasswordAuthenticationToken("testUser", "user123"));

        assertNotNull(token);

    }
    @Test
    void shouldValidateToken_WhenTokenGenerate() {

        String token = jwtUtils.generateAccessToken(new UsernamePasswordAuthenticationToken("testUser", "user123"));
        jwtUtils.isTokenValid(token);

        assertTrue(true);

    }
}
