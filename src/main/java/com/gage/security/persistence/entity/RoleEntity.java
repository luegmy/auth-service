package com.gage.security.persistence.entity;

import com.gage.security.util.RoleName;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity(name = "Rol")
@Table(name = "roles")
public class RoleEntity {
    public RoleEntity(RoleName roleName, List<PermissionEntity> permissions) {
        this.name = roleName;
        this.permissions=permissions;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private RoleName name;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "rol_permission",
            joinColumns = @JoinColumn(name = "rol_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id"))
    private List<PermissionEntity> permissions;

}
