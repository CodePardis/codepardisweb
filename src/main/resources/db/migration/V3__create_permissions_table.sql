CREATE TYPE operation AS ENUM('read','write','update','delete','all');
CREATE TABLE permissions(
                            id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            name VARCHAR(100) NOT NULL UNIQUE,
                            resource VARCHAR(50) NOT NULL,
                            operation operation NOT NULL,
                            created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);