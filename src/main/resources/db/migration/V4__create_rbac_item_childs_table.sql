-- 2026-12-09T18:19:46Z
CREATE TABLE rbac_item_childs (
    parent VARCHAR(64) NOT NULL,
    child VARCHAR(64) NOT NULL,
    PRIMARY KEY (parent, child),
    CONSTRAINT rbac_item_childs_parent_fk FOREIGN KEY (parent) REFERENCES rbac_items (name) ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT rbac_item_childs_child_fk FOREIGN KEY (child) REFERENCES rbac_items (name) ON DELETE CASCADE ON UPDATE CASCADE
);
CREATE INDEX idx_rbac_item_childs_child ON rbac_item_childs (child);
