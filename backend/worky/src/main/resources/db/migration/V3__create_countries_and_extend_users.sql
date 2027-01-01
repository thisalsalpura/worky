CREATE TABLE IF NOT EXISTS countries
(
    id        UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code      VARCHAR(2)   NOT NULL UNIQUE,
    name      VARCHAR(100) NOT NULL UNIQUE,
    dial      VARCHAR(10)  NOT NULL,
    flag_code VARCHAR(2)   NOT NULL UNIQUE
);

ALTER TABLE users
    ALTER COLUMN email TYPE VARCHAR(150),
    ADD COLUMN pronoun                VARCHAR(20),
    ADD COLUMN mobile_country_code_id UUID        NOT NULL REFERENCES countries (id),
    ADD COLUMN mobile_num             VARCHAR(14) NOT NULL,
    ADD COLUMN dob                    DATE,
    ADD COLUMN email_verified         BOOLEAN     NOT NULL DEFAULT FALSE,
    ADD COLUMN status                 VARCHAR(20) NOT NULL,
    ADD COLUMN address_line1          VARCHAR(255),
    ADD COLUMN address_line2          VARCHAR(255),
    ADD COLUMN city                   VARCHAR(50),
    ADD COLUMN postal_code            VARCHAR(10),
    ADD COLUMN country_id             UUID REFERENCES countries (id),
    ADD COLUMN profile_url            VARCHAR(512),
    ADD COLUMN linkedin_url           VARCHAR(512),
    ADD COLUMN github_url             VARCHAR(512),
    ADD CONSTRAINT uk_user_mobile UNIQUE (mobile_country_code_id, mobile_num);