package com.portfolio.nestdecoiam.entity;

import com.portfolio.nestdecoiam.entity.key.AccountRoleKey;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.domain.Persistable;

import java.time.Instant;
import java.util.Objects;

@Getter
@Entity
@Table(name = "account_roles")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AccountRoleEntity implements Persistable<AccountRoleKey> {
    @EmbeddedId
    private AccountRoleKey id;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @MapsId("accountId")
    @JoinColumn(name = "account_id")
    private AccountEntity account;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private RoleEntity role;

    @CreationTimestamp
    @Column(name = "assigned_at", nullable = false, updatable = false)
    private Instant assignedAt;

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(name = "assigned_by")
    private AccountEntity assignedBy;

    public AccountRoleEntity(AccountEntity account, RoleEntity role, AccountEntity assignedBy) {
        this.account = account;
        this.role = role;
        this.assignedBy = assignedBy;
        this.id = new AccountRoleKey(account.getId(), role.getId());
    }

    @Transient
    private boolean isNew = true;

    @Override
    public boolean isNew() {
        return isNew;
    }

    @PostPersist
    @PostLoad
    void markNotNew() {
        this.isNew = false;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof AccountRoleEntity that)) return false;
        return id != null && id.equals(that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
