package com.portfolio.nestdecocore.application.exception;

public interface BusinessErrorCode {
    String getDefaultMessage();
    ErrorType getErrorType();
}
