package com.portfolio.nestdecouser.domain.model.user;

import com.fasterxml.uuid.Generators;
import com.portfolio.core.dddabstraction.domain.Identifier;

import java.util.Objects;
import java.util.UUID;

public record UserId(UUID value) implements Identifier {
    public UserId {
        Objects.requireNonNull(value, "Id must not be null.");
    }

    public UserId() {
        this(Generators.timeBasedEpochGenerator().generate());
    }
}
