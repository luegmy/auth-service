CREATE TABLE IF NOT EXISTS permission (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL
);

INSERT IGNORE INTO permission (name) VALUES
    ('read'), ('create'), ('update'), ('delete'), ('manage');
