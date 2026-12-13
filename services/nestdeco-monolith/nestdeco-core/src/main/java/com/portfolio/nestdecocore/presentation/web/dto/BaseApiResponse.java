package com.portfolio.nestdecocore.presentation.web.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

import java.time.Instant;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public abstract class BaseApiResponse {
    private final Instant timestamp;
    private final boolean success;
    private final String message;

    protected BaseApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
        this.timestamp = Instant.now();
    }
}
