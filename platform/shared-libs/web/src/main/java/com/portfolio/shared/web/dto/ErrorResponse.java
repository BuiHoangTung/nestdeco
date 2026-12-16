package com.portfolio.shared.web.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

@Getter
//@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse<T> extends BaseResponse {
    private final String errorCode;
    private final T errors;
    private final String traceId;
    private final String path;

    private ErrorResponse(String errorCode,
                          String message,
                          T errors,
                          String traceId,
                          String path) {
        super(false, message);
        this.errorCode = errorCode;
        this.errors = errors;
        this.traceId = traceId;
        this.path = path;
    }

    public static <T> ErrorResponse<T> of(String errorCode,
                                          String message,
                                          T errors,
                                          String traceId,
                                          String path) {
        return new ErrorResponse<>(errorCode, message, errors, traceId, path);
    }
}
