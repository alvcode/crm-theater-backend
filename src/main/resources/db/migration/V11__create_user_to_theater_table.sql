-- 2026-12-11T22:22:10Z
CREATE TABLE user_to_theaters (
    id SERIAL PRIMARY KEY,
    user_id


    id SERIAL PRIMARY KEY,
    author_user_id INTEGER NOT NULL,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP(0) WITHOUT TIME ZONE NOT NULL,
    CONSTRAINT theaters_author_user_fk FOREIGN KEY (author_user_id) REFERENCES users (id) ON DELETE CASCADE ON UPDATE CASCADE
);
CREATE INDEX idx_theaters_author_user_id ON theaters (author_user_id);