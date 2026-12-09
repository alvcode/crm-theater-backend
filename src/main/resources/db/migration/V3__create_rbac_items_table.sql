-- 2026-12-09T17:59:24Z
CREATE TABLE rbac_items (
    id SERIAL PRIMARY KEY,
    name VARCHAR(64) NOT NULL,
    type SMALLINT NOT NULL,
    description TEXT,
    created_at TIMESTAMP(0) WITHOUT TIME ZONE NOT NULL
);
CREATE UNIQUE INDEX idx_rbac_items_name ON rbac_items (name);
CREATE UNIQUE INDEX idx_rbac_items_type ON rbac_items (type);