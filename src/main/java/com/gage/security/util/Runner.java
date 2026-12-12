package com.gage.security.util;

import com.gage.security.persistence.entity.RoleEntity;
import com.gage.security.persistence.entity.PermissionEntity;
import com.gage.security.persistence.entity.UserEntity;
import com.gage.security.persistence.repository.AuthorityRepository;
import com.gage.security.persistence.repository.PermissionRepository;
import com.gage.security.persistence.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class Runner implements CommandLineRunner {
    private final UserRepository userRepository;
    private final AuthorityRepository authorityRepository;
    private final PermissionRepository permissionRepository;

    @Override
    public void run(String... args) throws Exception {

        if(this.permissionRepository.count() == 0){
            this.permissionRepository.saveAll(List.of(
                    new PermissionEntity("read"),
                    new PermissionEntity("create"),
                    new PermissionEntity("update"),
                    new PermissionEntity("delete"),
                    new PermissionEntity("manage")
            ));
        }

        if (this.authorityRepository.count() == 0) {
            this.authorityRepository.saveAll(List.of(
                    new RoleEntity(RoleName.ADMIN, (List<PermissionEntity>) this.permissionRepository.findAll()),
                    new RoleEntity(RoleName.USER, this.permissionRepository.findByNameIn(List.of("read","create","update"))),
                    new RoleEntity(RoleName.GUEST,this.permissionRepository.findByNameIn(List.of("read")))
            ));
        }

        if (this.userRepository.count() == 0) {
            var encoders = PasswordEncoderFactories.createDelegatingPasswordEncoder();
            this.userRepository.saveAll(List.of(
                            new UserEntity("gage", encoders.encode("gage123"),
                                    Set.of(this.authorityRepository.findByName(RoleName.ADMIN).get()),
                            false,true,true,true),
                            new UserEntity("user", encoders.encode("user123"),
                                    Set.of(this.authorityRepository.findByName(RoleName.USER).get()),
                                    true,true,true,true),
                            new UserEntity("guest", encoders.encode("guest123"),
                                    Set.of(this.authorityRepository.findByName(RoleName.GUEST).get()),
                                    true,true,true,true)
                    )
            );
        }
    }
}
