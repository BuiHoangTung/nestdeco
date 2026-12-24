package com.portfolio.nestdecouser.application.user.exception;

import com.portfolio.shared.core.exception.BusinessErrorCode;
import com.portfolio.shared.core.exception.ErrorType;

public enum UserApplicationErrorCode implements BusinessErrorCode {
    USER_NOT_FOUND("User not found.", ErrorType.NOT_FOUND)

    ;

    UserApplicationErrorCode(String defaultMessage, ErrorType errorType) {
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
