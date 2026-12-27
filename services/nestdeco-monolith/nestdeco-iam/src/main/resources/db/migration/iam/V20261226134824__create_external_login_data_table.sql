CREATE TABLE external_login_data(
    id INT AUTO_INCREMENT PRIMARY KEY,
    account_id BINARY(16) NOT NULL,

    provider VARCHAR(20) NOT NULL,
    sub VARCHAR(255) NOT NULL,

    linked_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),

    CONSTRAINT uq_external_login_data_account_id_provider UNIQUE (account_id, provider),
    CONSTRAINT uq_external_login_data_provider_sub UNIQUE (provider, sub),

    CONSTRAINT ck_external_login_data_provider CHECK ( provider IN ('GOOGLE', 'FACEBOOK') ),

    CONSTRAINT fk_external_login_data_account_id FOREIGN KEY (account_id) REFERENCES accounts(id)
);