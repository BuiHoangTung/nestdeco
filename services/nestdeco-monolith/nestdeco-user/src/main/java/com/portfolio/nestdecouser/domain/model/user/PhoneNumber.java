package com.portfolio.nestdecouser.domain.model.user;

import com.portfolio.nestdecouser.domain.exception.UserDomainException;
import com.portfolio.nestdecouser.domain.exception.UserErrorCode;

import java.util.regex.Pattern;

public record PhoneNumber(String value) {
    private static final Pattern SEPARATORS = Pattern.compile("[\\s.\\-()]");
    private static final Pattern REGEX = Pattern.compile("^\\+84[35789][0-9]{8}$");

    public PhoneNumber {
        if(value == null || value.isBlank()) {
            throw new UserDomainException(UserErrorCode.USER_PHONE_VALUE_REQUIRED);
        }

        value = normalize(value);

        if(!REGEX.matcher(value).matches()) {
            throw new UserDomainException(UserErrorCode.USER_PHONE_VALUE_INVALID_FORMAT);
        }
    }

    private static String normalize(String raw) {
        String str = SEPARATORS.matcher(raw.trim()).replaceAll("");

        if(str.startsWith("+84")) return str;
        if(str.startsWith("84")) return "+" + str;
        if(str.startsWith("0")) return "+84" + str.substring(1);

        return str;
    }
}
