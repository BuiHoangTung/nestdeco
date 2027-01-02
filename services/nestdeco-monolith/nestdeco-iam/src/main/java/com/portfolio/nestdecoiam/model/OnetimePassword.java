package com.portfolio.nestdecoiam.model;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OnetimePassword {
    private String otp;
    private Instant expiryAt;
    private int verifyAttempts;
    private int resendAttempts;
    private Instant nextResendAt;
}
