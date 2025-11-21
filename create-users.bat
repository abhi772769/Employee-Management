@echo off
echo Creating test users...

REM Start MySQL client and execute SQL commands
mysql -u root -p1207 -e "USE employee_management_db; INSERT INTO users (username, password, role, created_date, last_modified_date) VALUES ('admin', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'ROLE_ADMIN', NOW(), NOW()), ('user', '$2a$10$CwTycUXWue0Thq9StjUM0uQxTmxRGRvsRWqr5hW.L.pUVK9YHGIEi', 'ROLE_USER', NOW(), NOW()) ON DUPLICATE KEY UPDATE password=VALUES(password), role=VALUES(role);"

echo Users created successfully!
echo.
echo Now run the application with: run-app.bat
