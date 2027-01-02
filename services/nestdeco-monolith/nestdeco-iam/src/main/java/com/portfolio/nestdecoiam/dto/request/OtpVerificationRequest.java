package com.portfolio.nestdecoiam.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record OtpVerificationRequest(
        @NotNull(message = "${iam.validation.otp.invalid}")
        @NotBlank(message = "${iam.validation.otp.invalid}")
        @Pattern(regexp = "^[0-9]{6}$", message = "${iam.validation.otp.invalid}")
        String otp,

        @NotNull(message = "${iam.validation.identifier.required}")
        @NotBlank(message = "${iam.validation.identifier.required}")
        @Email(message = "${iam.validation.email.format}")
        String identifier
) {}
