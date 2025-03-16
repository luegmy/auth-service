CREATE TABLE IF NOT EXISTS authority_permission (
    authority_id BIGINT,
    permission_id BIGINT,
    PRIMARY KEY (authority_id, permission_id),
    FOREIGN KEY (authority_id) REFERENCES authority(id) ON DELETE CASCADE,
    FOREIGN KEY (permission_id) REFERENCES permission(id) ON DELETE CASCADE
);

INSERT INTO authority_permission (authority_id, permission_id)
SELECT a.id, p.id FROM authority a CROSS JOIN permission p WHERE a.name = 'ADMIN'
ON DUPLICATE KEY UPDATE authority_id = authority_id;

INSERT INTO authority_permission (authority_id, permission_id)
SELECT a.id, p.id FROM authority a JOIN permission p ON p.name IN ('read', 'create', 'update') WHERE a.name = 'USER'
ON DUPLICATE KEY UPDATE authority_id = authority_id;

INSERT INTO authority_permission (authority_id, permission_id)
SELECT a.id, p.id FROM authority a JOIN permission p ON p.name = 'read' WHERE a.name = 'GUEST'
ON DUPLICATE KEY UPDATE authority_id = authority_id;
