package com.portfolio.nestdecoiam.service.impl;

import com.portfolio.nestdecoiam.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class AuthServiceImpl implements AuthService {
    @Override
    public String signupAccount(String email) {
        return "";
    }
}
