package com.portfolio.nestdecouser.domain.model.user;

import com.portfolio.nestdecouser.domain.exception.UserDomainException;
import com.portfolio.nestdecouser.domain.exception.UserErrorCode;

import java.util.regex.Pattern;

public record PhoneNumber(String value) {
    private static final Pattern REGEX = Pattern.compile("^(?:\\+84|84|0)[35789][0-9]{8}$");

    public PhoneNumber {
        if(value == null || value.isBlank()) {
            throw new UserDomainException(UserErrorCode.USER_PHONE_VALUE_REQUIRED);
        }

        if(!REGEX.matcher(value).matches()) {
            throw new UserDomainException(UserErrorCode.USER_PHONE_VALUE_INVALID_FORMAT);
        }

        value = normalize(value);
    }

    private static String normalize(String raw) { // -> Need fixed!!!
        return raw.startsWith("+84")
                ? raw
                : "+84" + raw.substring(1);
    }
}
