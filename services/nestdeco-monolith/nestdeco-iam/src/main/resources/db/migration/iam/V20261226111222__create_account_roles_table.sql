CREATE TABLE account_roles (
    account_id BINARY(16),
    role_id BIGINT,
    assigned_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    assigned_by BINARY(16) NULL,

    PRIMARY KEY (account_id, role_id),

    CONSTRAINT fk_account_roles_account_id FOREIGN KEY (account_id) REFERENCES accounts(id),
    CONSTRAINT fk_account_roles_role_id FOREIGN KEY (role_id) REFERENCES roles(id)
);