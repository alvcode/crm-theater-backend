-- 2026-12-11T19:32:21Z
ALTER TABLE rbac_assignments
    ADD CONSTRAINT rbac_assignment_user_id_fk FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE ON UPDATE CASCADE;
