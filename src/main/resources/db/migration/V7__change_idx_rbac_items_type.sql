-- 2026-12-10T20:56:09Z
DROP INDEX idx_rbac_items_type;
CREATE INDEX idx_rbac_items_type ON rbac_items (type);