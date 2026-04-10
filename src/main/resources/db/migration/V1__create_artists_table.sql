CREATE TABLE artists (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(100)  NOT NULL,
    slug        VARCHAR(50)   NOT NULL UNIQUE,
    bio         VARCHAR(500),
    genre       VARCHAR(100),
    avatar_url  VARCHAR(255),
    created_at  TIMESTAMP     NOT NULL,
    updated_at  TIMESTAMP
);