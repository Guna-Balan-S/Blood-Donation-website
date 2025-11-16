-- Run these commands after starting app or manually insert via SQL.
-- Create roles
INSERT INTO role (id, name) VALUES (1, 'ROLE_ADMIN') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO role (id, name) VALUES (2, 'ROLE_USER') ON DUPLICATE KEY UPDATE name=name;

-- IMPORTANT: create admin user using REST register endpoint or encode password manually using BCrypt.
