package com.portfolio.nestdecocore.presentation.web.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SuccessApiResponse<T> extends BaseApiResponse {
    private final T result;

    private SuccessApiResponse(String message, T result) {
        super(true, message);
        this.result = result;
    }

    public static <T> SuccessApiResponse<T> of(String message, T result) {
        return new SuccessApiResponse<>(message, result);
    }
}
