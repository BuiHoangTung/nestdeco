package com.portfolio.nestdecoiam.service;

import com.portfolio.nestdecoiam.dto.request.OtpVerificationRequest;
import com.portfolio.nestdecoiam.enums.OtpType;

public interface OtpService {
    void createAndStoreOtp(String identifier, OtpType otpType);
    String validateOtp(OtpVerificationRequest otpVerificationRequest);
    void resendOtp(String identifier, OtpType otpType);
}
