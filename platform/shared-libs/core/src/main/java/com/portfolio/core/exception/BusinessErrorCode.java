package com.portfolio.core.exception;

public interface BusinessErrorCode {
    String getDefaultMessage();
    ErrorType getErrorType();
}
