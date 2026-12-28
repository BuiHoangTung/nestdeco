package com.portfolio.nestdecoiam.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "roles")
public class RoleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", length = 20,nullable = false)
    private String code;

    @Column(name = "name", length = 50,nullable = false)
    private String name;

    @ManyToMany
    @JoinTable(
            name = "role_permissions",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    private Set<PermissionEntity> permissionEntities = new HashSet<>();


    public void addPermission(PermissionEntity permissionEntity) {
        Objects.requireNonNull(permissionEntity, "permission must not be null");

        if(this.permissionEntities.add(permissionEntity))
            permissionEntity.getRoleEntities().add(this);
    }

    public void removePermission(PermissionEntity permissionEntity) {
        Objects.requireNonNull(permissionEntity, "permission must not be null");

        if(this.permissionEntities.remove(permissionEntity))
            permissionEntity.getRoleEntities().remove(this);
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (!(o instanceof RoleEntity that)) return false;
        return id != null && id.equals(that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
