package com.gage.security.persistence.entity;

import com.gage.security.util.AuthorityName;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Entity(name = "authority")
public class AuthorityEntity {
    public AuthorityEntity(AuthorityName authorityName) {
        this.name = authorityName;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private AuthorityName name;

}
