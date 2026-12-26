CREATE TABLE permissions(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(100) NOT NULL,

    CONSTRAINT uq_permissions_code UNIQUE (code)
);