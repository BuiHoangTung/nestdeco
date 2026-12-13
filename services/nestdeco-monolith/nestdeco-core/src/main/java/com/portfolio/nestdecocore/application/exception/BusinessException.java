package com.portfolio.nestdecocore.application.exception;

public abstract class BusinessException extends RuntimeException{
    private final BusinessErrorCode businessErrorCode;

    protected BusinessException(BusinessErrorCode businessErrorCode, String detail) {
        super(detail);
        this.businessErrorCode = businessErrorCode;
    }

    protected BusinessException(BusinessErrorCode businessErrorCode,
                             String detail,
                             Throwable cause) {
        super(detail, cause);
        this.businessErrorCode = businessErrorCode;
    }

    protected BusinessException(BusinessErrorCode businessErrorCode) {
        this(businessErrorCode, businessErrorCode.getDefaultMessage());
    }

    public BusinessErrorCode getBusinessErrorCode() {
        return businessErrorCode;
    }
}
