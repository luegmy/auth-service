CREATE TABLE IF NOT EXISTS user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

INSERT IGNORE INTO user (username, password) VALUES
    ('gage', '$2a$10$GQpK1TSeSOtkbHma6ECQ4u9hKDr3NnovILo5fNRL.90a2OaKOmgp6'),
    ('user', '$2a$10$6zSRA/c26jo4o/7WELYNEe7momYgLOQIyFyU87B4M3XS5Q28bH3iG'),
    ('guest', '$2a$10$n4SE2g3fjaApHAzoCKG0JODgWMzmynfTyg6V.FEBKqJ44TxIb3ku.');
