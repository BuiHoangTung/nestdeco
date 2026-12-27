package com.portfolio.nestdecouser.domain.model.user;

import com.fasterxml.uuid.Generators;
import com.fasterxml.uuid.impl.TimeBasedEpochGenerator;
import com.portfolio.shared.core.dddabstraction.domain.Identifier;
import com.portfolio.nestdecouser.domain.exception.UserErrorCode;
import com.portfolio.nestdecouser.domain.exception.UserDomainException;

import java.util.UUID;

public record UserId(UUID value) implements Identifier {
    private static final TimeBasedEpochGenerator GENERATOR = Generators.timeBasedEpochGenerator();

    public UserId {
        if(value == null) {
            throw new UserDomainException(UserErrorCode.USER_ID_REQUIRED);
        }
    }

    public UserId() {
        this(GENERATOR.generate());
    }
}
