package com.portfolio.shared.web.exception;

import com.portfolio.shared.core.exception.BusinessErrorCode;
import com.portfolio.shared.core.exception.BusinessException;
import com.portfolio.shared.web.dto.BaseResponse;
import com.portfolio.shared.web.dto.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.accept.InvalidApiVersionException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    private final TraceIdProvider traceIdProvider;
//    private final MeterRegistry meterRegistry;

    public GlobalExceptionHandler(TraceIdProvider traceIdProvider) {
//        this.meterRegistry = meterRegistry;
        this.traceIdProvider = traceIdProvider;
    }

    @ExceptionHandler(CompletionException.class)
    public ResponseEntity<BaseResponse> handleCompletionException(CompletionException ex,
                                                                  WebRequest request) {
        if(ex.getCause() instanceof BusinessException be) {
            return handleBusinessException(be, request);
        }

        return handleUncaughtException(ex, request);
    }

    @ExceptionHandler({BusinessException.class})
    public ResponseEntity<BaseResponse> handleBusinessException(BusinessException ex,
                                                                WebRequest request) {
        String traceId = this.traceIdProvider.getTraceId();

        BusinessErrorCode errorCode = ex.getBusinessErrorCode();

        log.info("Business error, code={}, traceId={}", errorCode.name(), traceId);

        BaseResponse response = ErrorResponse.of(
                errorCode.name(),
                errorCode.getDefaultMessage(),
                null,
                traceId,
                this.extractPath(request)
        );

        return ResponseEntity
                .status(HttpErrorStatusMapper.map(errorCode.getErrorType()))
                .body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception,
                                                                              WebRequest request) {
        String traceId = this.traceIdProvider.getTraceId();
        Map<String, List<String>> errors = new HashMap<>();

        exception.getAllErrors().forEach(error -> {
            String field = error instanceof FieldError fieldError
                    ? fieldError.getField()
                    : error.getObjectName();
            errors.computeIfAbsent(field, details -> new ArrayList<>())
                    .add(error.getDefaultMessage());
        });

        CommonErrorCode errorCode = CommonErrorCode.VALIDATION_FAILED;

        log.info("Validation failed on fields: {}", errors.keySet());

        BaseResponse response = ErrorResponse.of(
                errorCode.name(),
                errorCode.getDefaultMessage(),
                errors,
                traceId,
                this.extractPath(request)
        );

        return ResponseEntity.status(errorCode.getHttpStatus()).body(response);
    }

    @ExceptionHandler(InvalidApiVersionException.class)
    public ResponseEntity<BaseResponse> handleInvalidApiVersionException(InvalidApiVersionException ex, WebRequest request) {
        String traceId = this.traceIdProvider.getTraceId();

        log.info("Invalid api version [{}]: {}", traceId, ex.getMessage(), ex);

        CommonErrorCode errorCode = CommonErrorCode.INVALID_API_VERSION;

        //        this.incrementErrorCounter(errorCode.name(), errorCode.getHttpStatus().value());

        BaseResponse response = ErrorResponse.of(
                errorCode.name(),
                errorCode.getDefaultMessage(),
                null,
                traceId,
                this.extractPath(request)
        );

        return ResponseEntity.status(errorCode.getHttpStatus()).body(response);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<BaseResponse> handleNoResourceFoundException(NoResourceFoundException ex, WebRequest request) {
        String traceId = this.traceIdProvider.getTraceId();

        log.info("Resource not found [{}]: {}", traceId, ex.getMessage(), ex);

        CommonErrorCode errorCode = CommonErrorCode.RESOURCE_NOT_FOUND;

//        this.incrementErrorCounter(errorCode.name(), errorCode.getHttpStatus().value());

        BaseResponse response = ErrorResponse.of(
                errorCode.name(),
                errorCode.getDefaultMessage(),
                null,
                traceId,
                this.extractPath(request)
        );

        return ResponseEntity.status(errorCode.getHttpStatus()).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse> handleUncaughtException(Exception ex, WebRequest request) {
        String traceId = this.traceIdProvider.getTraceId();

        log.error("Unhandled exception [{}]: {}", traceId, ex.getMessage(), ex);

        CommonErrorCode errorCode = CommonErrorCode.UNCAUGHT_EXCEPTION;

//        this.incrementErrorCounter(errorCode.name(), errorCode.getHttpStatus().value());

        BaseResponse response = ErrorResponse.of(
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

//    private void incrementErrorCounter(String errorCode, int statusCode) {
//        meterRegistry.counter("api_errors_total",
//                "error_code", errorCode,
//                "status_code", String.valueOf(statusCode)
//        ).increment();
//    }
}
