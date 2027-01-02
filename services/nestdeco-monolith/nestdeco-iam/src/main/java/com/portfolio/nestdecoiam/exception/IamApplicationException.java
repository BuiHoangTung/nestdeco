package com.portfolio.nestdecoiam.exception;

import com.portfolio.shared.core.exception.BusinessException;

public class IamApplicationException extends BusinessException {
    public IamApplicationException(IamErrorCode iamErrorCode) {
        super(iamErrorCode);
    }
}
