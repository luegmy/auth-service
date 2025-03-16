package com.gage.security.util;

import com.gage.security.persistence.entity.AuthorityEntity;
import com.gage.security.persistence.entity.PermissionEntity;
import com.gage.security.persistence.entity.UserEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Set;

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

        UserEntity user = new UserEntity();
        user.setUsername("testUser");

        PermissionEntity permission=new PermissionEntity();
        permission.setName("create");

        AuthorityEntity authority = new AuthorityEntity();
        authority.setName(RoleEnum.USER);
        authority.setPermissions(Set.of(permission));

        user.setAuthorities(Set.of(authority));

        String token = jwtUtils.generateAccessToken(user);

        assertNotNull(token);
    }
}
