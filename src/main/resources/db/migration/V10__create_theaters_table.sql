-- 2026-12-11T21:12:41Z
CREATE TABLE theaters (
    id SERIAL PRIMARY KEY,
    author_user_id INTEGER NOT NULL,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP(0) WITHOUT TIME ZONE NOT NULL,
    CONSTRAINT theaters_author_user_fk FOREIGN KEY (author_user_id) REFERENCES users (id) ON DELETE CASCADE ON UPDATE CASCADE
);
CREATE INDEX idx_theaters_author_user_id ON theaters (author_user_id);