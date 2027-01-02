package com.portfolio.nestdecoiam.service.impl;

import com.portfolio.nestdecoiam.dto.request.OtpVerificationRequest;
import com.portfolio.nestdecoiam.enums.OtpType;
import com.portfolio.nestdecoiam.service.OtpService;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.stream.Collectors;

@Service
public class OtpServiceImpl implements OtpService {
    private static final String OTP_VERIFICATION_KEY_PREFIX = "otp:";
    private static final String OTP_SUCCESS_VERIFICATION = "otp:verified:";
    private static final int OTP_RESEND_COOL_DOWN_SECONDS = 45;
    private static final int OTP_LENGTH = 6;
    private static final int OTP_VERIFY_ATTEMPTS = 5;
    private static final int OTP_RESEND_ATTEMPTS = 5;

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private String generateOtp() {
        return SECURE_RANDOM
                .ints(OTP_LENGTH)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining());
    }

    @Override
    public void createAndStoreOtp(String identifier, OtpType otpType) {

    }

    @Override
    public String validateOtp(OtpVerificationRequest otpVerificationRequest) {
        return "";
    }

    @Override
    public void resendOtp(String identifier, OtpType otpType) {

    }
}
