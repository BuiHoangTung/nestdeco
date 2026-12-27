package com.portfolio.nestdecouser.application.user.exception;

import com.portfolio.shared.core.exception.BusinessException;

public class UserApplicationException extends BusinessException {
    public UserApplicationException(UserApplicationErrorCode errorCode) {
        super(errorCode);
    }
}
