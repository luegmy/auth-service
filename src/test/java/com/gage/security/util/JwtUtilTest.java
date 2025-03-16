package com.gage.security.util;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertNotNull;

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
    void shouldGenerateToken_WhenUserIsValid() {

        String token = jwtUtils.generateAccessToken(new UsernamePasswordAuthenticationToken("testUser", "user123"));

        assertNotNull(token);

    }
}
