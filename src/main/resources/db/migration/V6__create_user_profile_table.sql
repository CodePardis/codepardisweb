CREATE TYPE gender AS ENUM ('male', 'female');

CREATE TABLE user_profile
(
    user_id       BIGINT PRIMARY KEY,
    profile_image VARCHAR(256) NULL,
    bio           VARCHAR(256) NULL,
    birth_date    DATE         NULL,
    gender        gender       NULL,
    city          VARCHAR(100) NULL,
    country       VARCHAR(100) NULL,
    website       VARCHAR(256) NULL,
    github_url    VARCHAR(256) NULL,
    linkedin_url  VARCHAR(256) NULL,

    CONSTRAINT fk_user_profile_user
        FOREIGN KEY (user_id)
            REFERENCES users (id)
            ON DELETE CASCADE
);