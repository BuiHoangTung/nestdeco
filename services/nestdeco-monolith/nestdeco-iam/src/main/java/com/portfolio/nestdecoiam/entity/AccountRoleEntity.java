package com.portfolio.nestdecoiam.entity;

import com.portfolio.nestdecoiam.entity.key.AccountRoleKey;
import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Getter
//@Setter
@Entity
@Table(name = "account_roles")
public class AccountRoleEntity {
    @EmbeddedId
    private AccountRoleKey id;

    @ManyToOne(
//            fetch = FetchType.LAZY,
//            optional = false
    )
    @MapsId("accountId")
    @JoinColumn(name = "account_id")
    private AccountEntity account;

    @ManyToOne(
//            fetch = FetchType.LAZY,
//            optional = false
    )
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private RoleEntity role;

    @CreationTimestamp
    @Column(name = "assigned_at", nullable = false, updatable = false)
    private Instant assignedAt;

    @ManyToOne(
//            fetch = FetchType.LAZY
    )
    @JoinColumn(name = "assigned_by")
    private AccountEntity assignedBy;
}
