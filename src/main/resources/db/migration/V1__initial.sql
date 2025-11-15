-- Tenants Table
CREATE SEQUENCE IF NOT EXISTS tenant_sequence START WITH 1 INCREMENT BY 50;

CREATE TABLE tenants
(
    id         BIGINT                      NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    name       VARCHAR(255)                NOT NULL,
    CONSTRAINT pk_tenants PRIMARY KEY (id)
);

ALTER TABLE tenants
    ADD CONSTRAINT uc_tenants_name UNIQUE (name);

CREATE INDEX idx_tenant_name ON tenants (name);

-- Roles Table
CREATE SEQUENCE IF NOT EXISTS role_sequence START WITH 1 INCREMENT BY 50;

CREATE TABLE roles
(
    id         BIGINT                      NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    name       VARCHAR(255)                NOT NULL,
    tenant_id  BIGINT                      NOT NULL,
    CONSTRAINT pk_roles PRIMARY KEY (id)
);

ALTER TABLE roles
    ADD CONSTRAINT uk_role_name_tenant UNIQUE (name, tenant_id);

CREATE INDEX idx_role_name ON roles (name);

ALTER TABLE roles
    ADD CONSTRAINT FK_ROLES_ON_TENANT FOREIGN KEY (tenant_id) REFERENCES tenants (id);

-- Users Table
CREATE SEQUENCE IF NOT EXISTS user_sequence START WITH 1 INCREMENT BY 50;

CREATE TABLE users
(
    id                 BIGINT                      NOT NULL,
    created_at         TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at         TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    tenant_id          BIGINT                      NOT NULL,
    email              VARCHAR(255)                NOT NULL,
    password           VARCHAR(255)                NOT NULL,
    role_id            BIGINT                      NOT NULL,
    enabled            BOOLEAN                     NOT NULL,
    account_non_locked BOOLEAN                     NOT NULL,
    CONSTRAINT pk_users PRIMARY KEY (id)
);

ALTER TABLE users
    ADD CONSTRAINT uc_users_email UNIQUE (email);

CREATE INDEX idx_user_email ON users (email);

ALTER TABLE users
    ADD CONSTRAINT FK_USERS_ON_ROLE FOREIGN KEY (role_id) REFERENCES roles (id);

ALTER TABLE users
    ADD CONSTRAINT FK_USERS_ON_TENANT FOREIGN KEY (tenant_id) REFERENCES tenants (id);

-- Refresh Tokens Table
CREATE SEQUENCE IF NOT EXISTS refresh_token_sequence START WITH 1 INCREMENT BY 50;

CREATE TABLE refresh_tokens
(
    id         BIGINT                      NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    token      VARCHAR(255)                NOT NULL,
    expiration TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    revoked    BOOLEAN                     NOT NULL,
    user_id    BIGINT                      NOT NULL,
    CONSTRAINT pk_refresh_tokens PRIMARY KEY (id)
);

ALTER TABLE refresh_tokens
    ADD CONSTRAINT uc_refresh_tokens_token UNIQUE (token);

ALTER TABLE refresh_tokens
    ADD CONSTRAINT FK_REFRESH_TOKENS_ON_USER FOREIGN KEY (user_id) REFERENCES users (id);

-- Guests Table
CREATE SEQUENCE IF NOT EXISTS guest_sequence START WITH 1 INCREMENT BY 50;

CREATE TABLE guests
(
    id         BIGINT                      NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    created_by VARCHAR(255)                NOT NULL,
    updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_by VARCHAR(255)                NOT NULL,
    tenant_id  BIGINT,
    name       VARCHAR(255)                NOT NULL,
    email      VARCHAR(255)                NOT NULL,
    phone      VARCHAR(255)                NOT NULL,
    notes      VARCHAR(255),
    CONSTRAINT pk_guests PRIMARY KEY (id)
);

ALTER TABLE guests
    ADD CONSTRAINT uk_guest_email_tenant UNIQUE (email, tenant_id);

ALTER TABLE guests
    ADD CONSTRAINT uk_guest_phone_tenant UNIQUE (phone, tenant_id);

CREATE INDEX idx_guest_email_tenant ON guests (email, tenant_id);

CREATE INDEX idx_guest_name_tenant ON guests (name, tenant_id);

CREATE INDEX idx_guest_phone_tenant ON guests (phone, tenant_id);

ALTER TABLE guests
    ADD CONSTRAINT FK_GUESTS_ON_TENANT FOREIGN KEY (tenant_id) REFERENCES tenants (id);