ALTER TABLE account_roles
ADD CONSTRAINT fk_account_roles_assigned_by FOREIGN KEY (assigned_by) REFERENCES accounts(id);