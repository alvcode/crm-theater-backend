-- 2026-12-06T13:50:33Z
CREATE TABLE user_tokens (
    user_id INT NOT NULL,
    token VARCHAR(100) NOT NULL,
    refresh_token VARCHAR(100) NOT NULL,
    expired_at INT NOT NULL
);
CREATE UNIQUE INDEX idx_user_tokens_token ON user_tokens (token);