package com.portfolio.nestdecoiam.service.impl;

import com.portfolio.nestdecoiam.repository.AccountRepository;
import com.portfolio.nestdecoiam.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    @Override
    public boolean ExistsByEmail(String email) {
        return this.accountRepository.existsAccountEntitiesByEmail(email);
    }
}
