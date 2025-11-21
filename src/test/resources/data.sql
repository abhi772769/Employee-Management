-- Insert test users
INSERT INTO users (username, password, role) VALUES 
('admin', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'ROLE_ADMIN'),  -- password: admin
('user', '$2a$10$CwTycUXWue0Thq9StjUM0uQxTmxRGRvsRWqr5hW.L.pUVK9YHGIEi', 'ROLE_USER');    -- password: password
