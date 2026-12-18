package com.portfolio.nestdecouser.domain.exception;

import com.portfolio.shared.core.exception.BusinessException;

public class UserDomainException extends BusinessException {

    public UserDomainException(UserErrorCode errorCode) {
        super(errorCode);
    }

    public UserDomainException(UserErrorCode errorCode, String message) {
        super(errorCode, message);
    }

    public UserDomainException(UserErrorCode errorCode,
                               String message,
                               Throwable cause) {
        super(errorCode, message, cause);
    }
}
