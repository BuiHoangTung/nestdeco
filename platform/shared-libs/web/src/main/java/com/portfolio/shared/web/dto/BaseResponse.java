package com.portfolio.shared.web.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
public abstract class BaseResponse {
    private final Instant timestamp;
    private final boolean success;
    private final String message;

    protected BaseResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
        this.timestamp = Instant.now();
    }
}
