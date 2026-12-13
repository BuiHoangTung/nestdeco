package com.portfolio.nestdecocore.presentation.web.exception;

import com.portfolio.nestdecocore.presentation.web.dto.BaseApiResponse;
import com.portfolio.nestdecocore.presentation.web.dto.ErrorApiResponse;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.accept.InvalidApiVersionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    private final TraceIdProvider traceIdProvider;
    private final MeterRegistry meterRegistry;

    public GlobalExceptionHandler(MeterRegistry meterRegistry,
                                  TraceIdProvider traceIdProvider) {
        this.meterRegistry = meterRegistry;
        this.traceIdProvider = traceIdProvider;
    }

    @ExceptionHandler(InvalidApiVersionException.class)
    public ResponseEntity<BaseApiResponse> handleInvalidApiVersionException(InvalidApiVersionException ex, WebRequest request) {
        String traceId = this.traceIdProvider.getTraceId();

        log.info("Invalid api version [{}]: {}", traceId, ex.getMessage(), ex);

        CommonErrorCode errorCode = CommonErrorCode.INVALID_API_VERSION;

        //        this.incrementErrorCounter(errorCode.name(), errorCode.getHttpStatus().value());

        BaseApiResponse response = ErrorApiResponse.of(
                errorCode.name(),
                errorCode.getDefaultMessage(),
                null,
                traceId,
                this.extractPath(request)
        );

        return ResponseEntity.status(errorCode.getHttpStatus()).body(response);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<BaseApiResponse> handleNoResourceFoundException(NoResourceFoundException ex, WebRequest request) {
        String traceId = this.traceIdProvider.getTraceId();

        log.info("Resource not found [{}]: {}", traceId, ex.getMessage(), ex);

        CommonErrorCode errorCode = CommonErrorCode.RESOURCE_NOT_FOUND;

//        this.incrementErrorCounter(errorCode.name(), errorCode.getHttpStatus().value());

        BaseApiResponse response = ErrorApiResponse.of(
                errorCode.name(),
                errorCode.getDefaultMessage(),
                null,
                traceId,
                this.extractPath(request)
        );

        return ResponseEntity.status(errorCode.getHttpStatus()).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseApiResponse> handleUncaughtException(Exception ex, WebRequest request) {
        String traceId = this.traceIdProvider.getTraceId();

        log.error("Unhandled exception [{}]: {}", traceId, ex.getMessage(), ex);

        CommonErrorCode errorCode = CommonErrorCode.UNCAUGHT_EXCEPTION;

//        this.incrementErrorCounter(errorCode.name(), errorCode.getHttpStatus().value());

        BaseApiResponse response = ErrorApiResponse.of(
                errorCode.name(),
                errorCode.getDefaultMessage(),
                null,
                traceId,
                this.extractPath(request)
        );

        return ResponseEntity.status(errorCode.getHttpStatus()).body(response);
    }

    private String extractPath(WebRequest request) {
        return request.getDescription(false).replace("uri=", "");
    }

    private void incrementErrorCounter(String errorCode, int statusCode) {
        meterRegistry.counter("api_errors_total",
                "error_code", errorCode,
                "status_code", String.valueOf(statusCode)
        ).increment();
    }
}
