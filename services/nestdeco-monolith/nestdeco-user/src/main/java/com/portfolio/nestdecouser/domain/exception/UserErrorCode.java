package com.portfolio.nestdecouser.domain.exception;

import com.portfolio.shared.core.exception.BusinessErrorCode;
import com.portfolio.shared.core.exception.ErrorType;

public enum UserErrorCode implements BusinessErrorCode {
    USER_ID_REQUIRED("User ID is required.", ErrorType.VALIDATION),

    USER_NAME_VALUE_REQUIRED("Value of user name is required.", ErrorType.VALIDATION),
    USER_NAME_VALUE_TOO_LONG("User name must not exceed 100 characters.", ErrorType.VALIDATION),

    USER_PHONE_VALUE_REQUIRED("Value of phone number is required.", ErrorType.VALIDATION),
    USER_PHONE_VALUE_INVALID_FORMAT("The phone number format is invalid.", ErrorType.VALIDATION),

    USER_GENDER_ALREADY_SET("Gender can only be set once.", ErrorType.CONFLICT),

    USER_DOB_VALUE_REQUIRED("Value of date of birth is required.", ErrorType.VALIDATION),
    USER_DOB_VALUE_IN_FUTURE("Date of birth must not be in the future.", ErrorType.VALIDATION),
    USER_DOB_ALREADY_SET("Date of birth can only be set once.", ErrorType.CONFLICT),

    USER_AVATAR_KEY_VALUE_REQUIRED("Value of avatar key is required.", ErrorType.VALIDATION)
    ;

    UserErrorCode(String defaultMessage, ErrorType errorType) {
        this.defaultMessage = defaultMessage;
        this.errorType = errorType;
    }

    private final String defaultMessage;
    private final ErrorType errorType;

    @Override
    public String getDefaultMessage() {
        return this.defaultMessage;
    }

    @Override
    public ErrorType getErrorType() {
        return this.errorType;
    }
}
