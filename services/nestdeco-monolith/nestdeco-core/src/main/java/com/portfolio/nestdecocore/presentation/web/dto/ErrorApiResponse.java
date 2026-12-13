package com.portfolio.nestdecocore.presentation.web.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorApiResponse<T> extends BaseApiResponse {
    private final String errorCode;
    private final T errors;
    private final String traceId;
    private final String path;

    private ErrorApiResponse(String errorCode,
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

    public static <T> ErrorApiResponse<T> of(String errorCode,
                                             String message,
                                             T errors,
                                             String traceId,
                                             String path) {
        return new ErrorApiResponse<>(errorCode, message, errors, traceId, path);
    }
}
