package com.portfolio.nestdecouser.domain.model.user;

import com.portfolio.nestdecouser.domain.exception.UserErrorCode;
import com.portfolio.nestdecouser.domain.exception.UserDomainException;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Objects;

public record DateOfBirth(LocalDate value) {
    private static final ZoneId ZONE = ZoneId.of("Asia/Ho_Chi_Minh");

    public DateOfBirth {
        if(value == null) {
            throw new UserDomainException(UserErrorCode.USER_DOB_VALUE_REQUIRED);
        }

        if(value.isAfter(LocalDate.now(ZONE))) {
            throw new UserDomainException(UserErrorCode.USER_DOB_VALUE_IN_FUTURE);
        }
    }
}
