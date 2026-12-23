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

        @NotNull(message = "{user.validation.phoneNumber.required}")
        @NotBlank(message = "{user.validation.phoneNumber.required}")
        @Pattern(regexp = "^(?:\\+84|84|0)[35789][0-9]{8}$",
                message = "{user.validation.phoneNumber.format}")
        String phoneNumber
) {}
