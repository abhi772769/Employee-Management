@echo off
echo Starting Employee Management Application...
echo.
echo This will automatically create test users and sample data
echo.
echo Admin user: username=admin, password=admin
echo Regular user: username=user, password=password
echo.
echo Once the application is running, you can test it with:
echo 1. POST http://localhost:8080/api/auth/login with {"username":"admin","password":"admin"}
echo 2. Use the returned token in the Authorization header: Bearer YOUR_TOKEN
echo 3. GET http://localhost:8080/api/employees
echo.
mvn spring-boot:run -DskipTests
