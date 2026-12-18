package com.portfolio.shared.web.exception;

import com.portfolio.shared.core.exception.ErrorType;
import org.springframework.http.HttpStatus;

import java.util.Objects;

public final class HttpErrorStatusMapper {
    private HttpErrorStatusMapper() {}

    public static HttpStatus map(ErrorType errorType) {
        Objects.requireNonNull(errorType, "errorType must not be null");

        return switch (errorType) {
            case VALIDATION -> HttpStatus.BAD_REQUEST;
            case NOT_FOUND -> HttpStatus.NOT_FOUND;
            case CONFLICT -> HttpStatus.CONFLICT;
            case FAILURE -> HttpStatus.INTERNAL_SERVER_ERROR;
            case UNAUTHORIZED -> HttpStatus.UNAUTHORIZED;
            case FORBIDDEN -> HttpStatus.FORBIDDEN;
        };
    }
}
