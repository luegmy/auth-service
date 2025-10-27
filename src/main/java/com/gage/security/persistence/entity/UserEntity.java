package com.gage.security.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@NoArgsConstructor
@Entity(name = "User")
@Table(name = "users",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "username")
        })
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String password;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_rol",
            joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id", referencedColumnName = "id"))
    private Set<RoleEntity> authorities = new HashSet<>();

    private boolean enabled = true;           // Cuenta activa/inactiva
    private boolean accountNonLocked = true;  // Cuenta bloqueada
    private boolean accountNonExpired = true; // Cuenta expirada
    private boolean credentialsNonExpired = true; // Credenciales expiradas


    public UserEntity(String username, String password, Set<RoleEntity> authorities) {
        this.username = username;
        this.password = password;
        this.authorities = authorities;
    }

    public UserEntity(String username, String password, Set<RoleEntity> authorities,
                      boolean enabled, boolean accountNonLocked, boolean accountNonExpired, boolean credentialsNonExpired) {
        this.username = username;
        this.password = password;
        this.authorities = authorities;
        this.enabled = enabled;
        this.accountNonLocked = accountNonLocked;
        this.accountNonExpired = accountNonExpired;
        this.credentialsNonExpired = credentialsNonExpired;
    }
}
