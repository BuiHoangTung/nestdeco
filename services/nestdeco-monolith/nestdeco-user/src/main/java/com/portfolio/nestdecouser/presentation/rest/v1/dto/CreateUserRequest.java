package com.portfolio.nestdecouser.presentation.rest.v1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotNull(message = "{user.validation.name.required}")
        @NotBlank(message = "{user.validation.name.required}")
        @Size(max = 100, message = "{user.validation.name.length}")
        String name,

        @NotNull(message = "Phone number is mandatory.")
        @NotBlank(message = "Phone number is mandatory.")
        @Pattern(regexp = "^(?:\\+84|84|0)[35789][0-9]{8}$",
                message = "The phone number format is invalid.")
        String phoneNumber
) {}
