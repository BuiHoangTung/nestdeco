package com.portfolio.nestdecoiam.enums;

import lombok.Getter;

@Getter
public enum OtpType {
    SIGNUP(10, 60)
    ;
    OtpType(int expiryTimeMinutes, int ttlMinutes) {
        this.expiryTimeMinutes = expiryTimeMinutes;
        this.ttlMinutes = ttlMinutes;
    }

    private final int expiryTimeMinutes;
    private final int ttlMinutes;
}
