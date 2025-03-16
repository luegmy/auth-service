CREATE TABLE IF NOT EXISTS user_authority (
    user_id BIGINT,
    authority_id BIGINT,
    PRIMARY KEY (user_id, authority_id),
    FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
    FOREIGN KEY (authority_id) REFERENCES authority(id) ON DELETE CASCADE
);

INSERT INTO user_authority (user_id, authority_id)
SELECT u.id, a.id FROM user u JOIN authority a ON a.name = 'ADMIN' WHERE u.username = 'gage'
ON DUPLICATE KEY UPDATE user_id = user_id;

INSERT INTO user_authority (user_id, authority_id)
SELECT u.id, a.id FROM user u JOIN authority a ON a.name = 'USER' WHERE u.username = 'user'
ON DUPLICATE KEY UPDATE user_id = user_id;

INSERT INTO user_authority (user_id, authority_id)
SELECT u.id, a.id FROM user u JOIN authority a ON a.name = 'GUEST' WHERE u.username = 'guest'
ON DUPLICATE KEY UPDATE user_id = user_id;
