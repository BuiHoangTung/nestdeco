package com.portfolio.nestdecoiam.entity.key;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
public record AccountRoleKey(
        @Column(name = "account_id")
        UUID accountId,
        @Column(name = "role_id")
        Long roleId
) implements Serializable {}
