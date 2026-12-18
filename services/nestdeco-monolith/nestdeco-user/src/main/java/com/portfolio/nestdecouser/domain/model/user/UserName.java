package com.portfolio.nestdecouser.domain.model.user;

import com.portfolio.nestdecouser.domain.exception.UserErrorCode;
import com.portfolio.nestdecouser.domain.exception.UserDomainException;

import java.text.Normalizer;

public record UserName(String value) {
    private static final int MAX_LENGTH = 100;

    public UserName {
        if(value == null || value.isBlank()) {
            throw new UserDomainException(UserErrorCode.USER_NAME_VALUE_REQUIRED);
        }

        value = Normalizer.normalize(value.strip(), Normalizer.Form.NFC); // -> Learn more about this!!!

        if(value.length() > MAX_LENGTH ) {
            throw new UserDomainException(UserErrorCode.USER_NAME_VALUE_TOO_LONG);
        }
    }
}
