package com.gage.security.persistence.entity;

import com.gage.security.util.AuthorityName;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity(name = "authority")
public class AuthorityEntity {
    public AuthorityEntity(AuthorityName authorityName, List<PermissionEntity> permissions) {
        this.name = authorityName;
        this.permissions=permissions;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private AuthorityName name;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "authority_permission",
            joinColumns = @JoinColumn(name = "authority_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id"))
    private List<PermissionEntity> permissions;

}
