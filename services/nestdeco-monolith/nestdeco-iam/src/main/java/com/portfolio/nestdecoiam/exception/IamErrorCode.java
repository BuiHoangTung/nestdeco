package com.portfolio.nestdecoiam.exception;

import com.portfolio.shared.core.exception.BusinessErrorCode;
import com.portfolio.shared.core.exception.ErrorType;

public enum IamErrorCode implements BusinessErrorCode {
    ACCOUNT_ALREADY_EXISTS("Account already exists.", ErrorType.CONFLICT),

    ;
    IamErrorCode(String defaultMessage, ErrorType errorType) {
        this.defaultMessage = defaultMessage;
        this.errorType = errorType;
    }

    private final String defaultMessage;
    private final ErrorType errorType;

    @Override
    public String getDefaultMessage() {
        return "";
    }

    @Override
    public ErrorType getErrorType() {
        return null;
    }
}
