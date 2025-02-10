package com.gage.security.util;

import com.gage.security.persistence.entity.AuthorityEntity;
import com.gage.security.persistence.entity.UserEntity;
import com.gage.security.persistence.repository.AuthorityRepository;
import com.gage.security.persistence.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class Runner implements CommandLineRunner {
    private final UserRepository userRepository;
    private final AuthorityRepository authorityRepository;


    @Override
    public void run(String... args) throws Exception {

        if (this.authorityRepository.count() == 0) {
            this.authorityRepository.saveAll(List.of(
                    new AuthorityEntity(AuthorityName.ADMIN),
                    new AuthorityEntity(AuthorityName.READ),
                    new AuthorityEntity(AuthorityName.WRITE)
            ));
        }

        if (this.userRepository.count() == 0) {
            var encoders = PasswordEncoderFactories.createDelegatingPasswordEncoder();
            this.userRepository.saveAll(List.of(
                            new UserEntity("uncledave", encoders.encode("UncleDave123"), Set.of(this.authorityRepository.findByName(AuthorityName.ADMIN).get())),
                            new UserEntity("user01", "User01123", Set.of(this.authorityRepository.findByName(AuthorityName.READ).get())),
                            new UserEntity("user02", "User02123", Set.of(this.authorityRepository.findByName(AuthorityName.WRITE).get()))
                    )
            );
        }
    }
}
