package com.portfolio.nestdecoiam.service.impl;

import com.aventrix.jnanoid.jnanoid.NanoIdUtils;
import com.portfolio.nestdecoiam.exception.IamApplicationException;
import com.portfolio.nestdecoiam.exception.IamErrorCode;
import com.portfolio.nestdecoiam.service.AccountService;
import com.portfolio.nestdecoiam.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Service
@RequiredArgsConstructor
class AuthServiceImpl implements AuthService {
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private final AccountService accountService;

    @Override
    public String signupAccount(String identifier) {
        if(this.accountService.ExistsByEmail(identifier)) {
            throw new IamApplicationException(IamErrorCode.ACCOUNT_ALREADY_EXISTS);
        }

        return "";
    }

    private String generateRandomUsername() {
        return NanoIdUtils.randomNanoId(SECURE_RANDOM, NanoIdUtils.DEFAULT_ALPHABET, 10);
    }
}
