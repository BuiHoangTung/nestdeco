package com.portfolio.shared.core.exception;

public interface BusinessErrorCode {
    String getDefaultMessage();
    ErrorType getErrorType();
    String name();
}
