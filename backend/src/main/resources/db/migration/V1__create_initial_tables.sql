
-- V1: Initial ClaimFlow database tables

-- 1. Organisations
CREATE TABLE organisations (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(30) NOT NULL UNIQUE,
    name VARCHAR(200) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 2. Branches
CREATE TABLE branches (
    id BIGSERIAL PRIMARY KEY,
    organisation_id BIGINT NOT NULL
        REFERENCES organisations(id),
    code VARCHAR(30) NOT NULL,
    name VARCHAR(150) NOT NULL,
    city VARCHAR(100),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    UNIQUE (organisation_id, code)
);

-- 3. Application users
CREATE TABLE app_users (
    id BIGSERIAL PRIMARY KEY,
    organisation_id BIGINT NOT NULL
        REFERENCES organisations(id),
    branch_id BIGINT
        REFERENCES branches(id),
    username VARCHAR(100) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(40) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_user_role CHECK (
        role IN (
            'ADMINISTRATOR',
            'CONTACT_CENTRE_AGENT',
            'CLAIMS_EXECUTIVE',
            'TECHNICAL_OFFICER',
            'SERVICE_PARTNER',
            'FINANCE'
        )
    ),

    UNIQUE (organisation_id, username)
);

-- 4. Claims
CREATE TABLE claims (
    id BIGSERIAL PRIMARY KEY,
    organisation_id BIGINT NOT NULL
        REFERENCES organisations(id),
    branch_id BIGINT NOT NULL
        REFERENCES branches(id),
    claim_number VARCHAR(50) NOT NULL,
    status VARCHAR(40) NOT NULL DEFAULT 'REGISTERED',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    UNIQUE (branch_id, claim_number)
);

-- 5. Indexes
CREATE INDEX idx_users_organisation
    ON app_users(organisation_id);

CREATE INDEX idx_claims_organisation
    ON claims(organisation_id);

CREATE INDEX idx_claims_branch
    ON claims(branch_id);

-- 6. Initial organisation
INSERT INTO organisations (code, name)
VALUES (
    'SUVIDHA',
    'Suvidha Assure Services Private Limited'
);

-- 7. Initial branch
INSERT INTO branches (
    organisation_id,
    code,
    name,
    city
)
SELECT
    id,
    'NOIDA',
    'Noida Contact Centre',
    'Noida'
FROM organisations
WHERE code = 'SUVIDHA';
