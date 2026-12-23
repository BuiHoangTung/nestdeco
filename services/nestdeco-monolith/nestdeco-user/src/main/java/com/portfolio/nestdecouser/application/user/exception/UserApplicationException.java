package com.portfolio.nestdecouser.application.user.exception;

import com.portfolio.shared.core.exception.BusinessErrorCode;
import com.portfolio.shared.core.exception.BusinessException;

public class UserApplicationException extends BusinessException {
    protected UserApplicationException(BusinessErrorCode businessErrorCode) {
        super(businessErrorCode);
    }
}
