CREATE TABLE links (
    id          BIGSERIAL PRIMARY KEY,
    artist_id   BIGINT        NOT NULL REFERENCES artists(id) ON DELETE CASCADE,
    title       VARCHAR(100)  NOT NULL,
    url         VARCHAR(500)  NOT NULL,
    platform    VARCHAR(50),
    position    INTEGER       NOT NULL DEFAULT 0,
    created_at  TIMESTAMP     NOT NULL
);