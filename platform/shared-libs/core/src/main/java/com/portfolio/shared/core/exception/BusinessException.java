package com.portfolio.shared.core.exception;


public abstract class BusinessException extends RuntimeException{
    private final BusinessErrorCode businessErrorCode;

    protected BusinessException(BusinessErrorCode businessErrorCode) {
        super(businessErrorCode.getDefaultMessage());
        this.businessErrorCode = businessErrorCode;
    }

    protected BusinessException(BusinessErrorCode businessErrorCode, String message) {
        super(message);
        this.businessErrorCode = businessErrorCode;
    }

    protected BusinessException(BusinessErrorCode businessErrorCode,
                             String message,
                             Throwable cause) {
        super(message, cause);
        this.businessErrorCode = businessErrorCode;
    }

    public BusinessErrorCode getBusinessErrorCode() {
        return businessErrorCode;
    }
}
