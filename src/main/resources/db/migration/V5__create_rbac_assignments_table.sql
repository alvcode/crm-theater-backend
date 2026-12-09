-- 2026-12-09T18:20:12Z
CREATE TABLE rbac_assignments (
    item_name VARCHAR(64) NOT NULL,
    user_id INTEGER NOT NULL,
    created_at TIMESTAMP(0) WITHOUT TIME ZONE NOT NULL,
    PRIMARY KEY (item_name, user_id),
    CONSTRAINT rbac_assignment_item_name_fk FOREIGN KEY (item_name) REFERENCES rbac_items (name) ON DELETE CASCADE ON UPDATE CASCADE
);
CREATE INDEX idx_rbac_assignments_user_id ON rbac_assignments (user_id);