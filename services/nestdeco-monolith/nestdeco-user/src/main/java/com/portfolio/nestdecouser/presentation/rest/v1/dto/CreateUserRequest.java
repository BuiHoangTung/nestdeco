package com.portfolio.nestdecouser.presentation.rest.v1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateUserRequest(
        @NotNull(message = "Name is mandatory.")
        @NotBlank(message = "Name is mandatory.")
        String name,

        @NotNull(message = "Phone number is mandatory.")
        @NotBlank(message = "Phone number is mandatory.")
        @Pattern(regexp = "^(?:\\+84|84|0)[35789][0-9]{8}$",
                message = "The phone number format is invalid.")
        String phoneNumber
) {}
