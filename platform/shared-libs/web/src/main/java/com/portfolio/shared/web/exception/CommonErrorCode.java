package com.portfolio.shared.web.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum CommonErrorCode  {
    UNCAUGHT_EXCEPTION("An unexpected error occurred. Please try again later.", HttpStatus.INTERNAL_SERVER_ERROR),
    RESOURCE_NOT_FOUND("Requested resource does not exist.", HttpStatus.NOT_FOUND),
    INVALID_API_VERSION("Invalid API version.", HttpStatus.BAD_REQUEST),
    VALIDATION_FAILED("Request validation failed.", HttpStatus.BAD_REQUEST),

    ;

    CommonErrorCode(String defaultMessage, HttpStatus httpStatus) {
        this.defaultMessage = defaultMessage;
        this.httpStatus = httpStatus;
    }

    private final String defaultMessage;
    private final HttpStatus httpStatus;
}
