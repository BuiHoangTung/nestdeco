CREATE TABLE accounts(
    id BINARY(16) PRIMARY KEY,
    username VARCHAR(30) NOT NULL,
    email VARCHAR(255) NULL,
    password_hash VARCHAR(255) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    email_verified_at DATETIME DEFAULT NULL,

    failed_login_count INT NOT NULL DEFAULT 0,
    locked_until DATETIME(6) NULL,

    version INT NOT NULL DEFAULT 0,

    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),


    CONSTRAINT uq_accounts_username UNIQUE (username),
    CONSTRAINT uq_accounts_email UNIQUE (email),

    CONSTRAINT ck_accounts_status CHECK ( status IN ('ACTIVE', 'DISABLED') )
);