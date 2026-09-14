CREATE TABLE roles_permissions(
                                  role_id BIGINT NOT NULL,
                                  permission_id BIGINT NOT NULL,
                                  granted_at TIMESTAMPTZ DEFAULT NOW(),
                                  PRIMARY KEY (role_id, permission_id),
                                  CONSTRAINT fk_roles_permissions_roles FOREIGN KEY (role_id)
                                      REFERENCES roles(id)
                                      ON DELETE CASCADE,
                                  CONSTRAINT fk_roles_permissions_permissions FOREIGN KEY (permission_id)
                                      REFERENCES permissions(id)
                                      ON DELETE CASCADE
);