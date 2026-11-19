
CREATE TYPE user_status AS ENUM (
    'pending',
    'active',
    'suspended',
    'banned',
    'deleted'
    );

CREATE TABLE users
(
    id                    BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    first_name            VARCHAR(50)  NOT NULL,
    last_name             VARCHAR(50)  NOT NULL,
    email                 VARCHAR(256) NOT NULL UNIQUE,
    phone_number          VARCHAR(13)  NOT NULL UNIQUE,
    password              VARCHAR(256) NOT NULL,
    status                user_status  NOT NULL DEFAULT 'pending',
    email_verified        BOOLEAN      NOT NULL DEFAULT FALSE,
    phone_number_verified BOOLEAN      NOT NULL DEFAULT FALSE,
    created_at            TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    updated_at            TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    last_login_at         TIMESTAMPTZ  NULL,
    role_id               BIGINT       NOT NULL,
    CONSTRAINT fk_users_role
        FOREIGN KEY (role_id)
            REFERENCES roles (id)
);