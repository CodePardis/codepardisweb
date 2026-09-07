CREATE TYPE plan AS ENUM ('foundation', 'professional', 'organizational');
CREATE TYPE service AS ENUM ('wordpress', 'custom_coded', 'support', 'other');

CREATE TABLE contact_requests
(
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    full_name    VARCHAR(100) NOT NULL,
    email        VARCHAR(255),
    phone_number VARCHAR(11)  NOT NULL,
    plan         plan         NOT NULL,
    service      service      NOT NULL,
    description  TEXT         NOT NULL,
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT NOW()
);