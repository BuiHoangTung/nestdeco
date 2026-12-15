package com.portfolio.core.exception;

import java.util.Objects;

public abstract class BusinessException extends RuntimeException{
    private final BusinessErrorCode businessErrorCode;

    protected BusinessException(BusinessErrorCode businessErrorCode, String message) {
        super(message);
        this.businessErrorCode = businessErrorCode;
    }

    protected BusinessException(BusinessErrorCode businessErrorCode) {
        this(businessErrorCode, businessErrorCode.getDefaultMessage());
    }

    protected BusinessException(BusinessErrorCode businessErrorCode,
                             String message,
                             Throwable cause) {
        super(message, cause);
        this.businessErrorCode = businessErrorCode;
    }

    protected BusinessException(BusinessErrorCode businessErrorCode, Throwable cause) {
        this(businessErrorCode, businessErrorCode.getDefaultMessage(), cause);
    }

    public BusinessErrorCode getBusinessErrorCode() {
        return businessErrorCode;
    }
}
