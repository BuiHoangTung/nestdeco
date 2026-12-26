package com.portfolio.nestdecouser.application.user.query.handler;

import com.portfolio.nestdecouser.application.user.query.result.UserResult;

import java.util.Optional;
import java.util.UUID;

public interface UserReader {
    Optional<UserResult> findById(UUID userId);
}
