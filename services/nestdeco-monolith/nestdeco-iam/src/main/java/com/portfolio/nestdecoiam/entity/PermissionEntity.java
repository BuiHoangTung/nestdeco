package com.portfolio.nestdecoiam.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "permissions")
public class PermissionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", length = 100, nullable = false)
    private String code;

    @ManyToMany(mappedBy = "permissionEntities")
    private Set<RoleEntity> roleEntities = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (!(o instanceof PermissionEntity that)) return false;
        return id != null && id.equals(that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
