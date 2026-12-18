package com.portfolio.nestdecouser.domain.model.user;

import com.portfolio.nestdecouser.domain.exception.UserErrorCode;
import com.portfolio.nestdecouser.domain.exception.UserDomainException;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Objects;

public record DateOfBirth(LocalDate value) {
    public DateOfBirth {
        if(value == null) {
            throw new UserDomainException(UserErrorCode.USER_DOB_VALUE_REQUIRED);
        }
    }

    public static DateOfBirth of(LocalDate value, Clock clock) {
        Objects.requireNonNull(clock, "Clock must not be null.");

        DateOfBirth dob = new DateOfBirth(value);

        if(dob.value().isAfter(LocalDate.now(clock))) {
            throw new UserDomainException(UserErrorCode.USER_DOB_VALUE_IN_FUTURE);
        }
        return dob;
    }
}
