CREATE TABLE role_permissions(
    role_id BIGINT,
    permission_id BIGINT,

    PRIMARY KEY (role_id, permission_id),

    CONSTRAINT fk_role_permissions_role_id FOREIGN KEY (role_id) REFERENCES roles(id),
    CONSTRAINT fk_role_permissions_permission_id FOREIGN KEY (permission_id) REFERENCES permissions(id)
);