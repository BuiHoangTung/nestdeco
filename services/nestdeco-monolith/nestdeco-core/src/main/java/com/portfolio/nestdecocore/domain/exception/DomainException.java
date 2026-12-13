package com.portfolio.nestdecocore.domain.exception;

public abstract class DomainException extends RuntimeException {
    private final DomainErrorCode domainErrorCode;

    protected DomainException(DomainErrorCode domainErrorCode) {
        super(domainErrorCode.getMessage());
        this.domainErrorCode = domainErrorCode;
    }

    protected DomainException(DomainErrorCode domainErrorCode, Throwable cause) {
        super(domainErrorCode.getMessage(), cause);
        this.domainErrorCode = domainErrorCode;
    }

    public DomainErrorCode getDomainErrorCode() {
        return this.domainErrorCode;
    }
}
