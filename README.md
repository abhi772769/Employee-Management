# Employee Management System

A comprehensive Spring Boot REST API for managing employees, departments, and roles with advanced features.

## Features

### Core Functionality
- **CRUD Operations**: Full Create, Read, Update, Delete for Employees, Departments, and Roles
- **Relationships**: Employees belong to Departments
- **Validation**: Input validation with custom error messages
- **Exception Handling**: Global exception handler for consistent error responses
- **Pagination & Sorting**: Paginated API responses for large datasets
- **Auditing**: Automatic tracking of created/modified dates

### Security
- **Basic Authentication**: Role-based access (USER, ADMIN)
- **API Security**: Protected endpoints with different permissions

### Monitoring & Documentation
- **Spring Boot Actuator**: Health checks, metrics, environment info
- **Swagger/OpenAPI**: Interactive API documentation at `/swagger-ui.html`

### Database
- **H2** (in-memory for demo)
- **JPA/Hibernate** with automatic schema creation

## Technologies Used
- Java 21
- Spring Boot 3.2.5
- Spring Data JPA
- Spring Security
- MySQL
- H2 (testing)
- Maven
- Swagger/OpenAPI
- JUnit 5
- RestAssured
- JaCoCo (code coverage)

## Getting Started

### Prerequisites
- Java 21
- Maven 3.6+

### Installation
1. Clone the repository
2. Run the application (H2 in-memory DB included):
   ```bash
   mvn spring-boot:run
   ```

### API Endpoints

#### Employees
- `GET /api/employees?page=0&size=10&sort=id,desc` - Get paginated employees
- `GET /api/employees/{id}` - Get employee by ID
- `POST /api/employees` - Create new employee
- `PUT /api/employees/{id}` - Update employee
- `DELETE /api/employees/{id}` - Delete employee
- `GET /api/employees/search/email?email=user@example.com` - Find by email
- `GET /api/employees/search/salary?salary=50000` - Find by salary greater than

#### Departments
- `GET /api/departments?page=0&size=10` - Get paginated departments
- `GET /api/departments/{id}` - Get department by ID
- `POST /api/departments` - Create new department
- `PUT /api/departments/{id}` - Update department
- `DELETE /api/departments/{id}` - Delete department

#### Roles
- `GET /api/roles?page=0&size=10` - Get paginated roles
- `GET /api/roles/{id}` - Get role by ID
- `POST /api/roles` - Create new role
- `PUT /api/roles/{id}` - Update role
- `DELETE /api/roles/{id}` - Delete role

#### Monitoring
- `GET /actuator/health` - Application health
- `GET /actuator/info` - Application info
- `GET /actuator/metrics` - Metrics
- `GET /actuator/env` - Environment properties

### Authentication
- **JWT Authentication**: Stateless token-based auth
- **Login Endpoint**: `POST /api/auth/login` with `{"username": "admin", "password": "admin"}`
- **Use Token**: Include `Authorization: Bearer <token>` in headers

Default users:
- **Admin**: username `admin`, password `admin` (full access)
- **User**: username `user`, password `password` (read-only)

## Testing
- **Unit Tests**: 
  - Service layer with Mockito and JUnit 5
  - Repository layer with JUnit 5 and DataJpaTest
- **Integration Tests**: API endpoints with RestAssured and JUnit 5
- **Test Coverage**: JaCoCo reports

Run tests with:
```bash
mvn test
```

View coverage report:
```bash
mvn verify
open target/site/jacoco/index.html
```

## Architecture
- **Controller Layer**: REST endpoints
- **Service Layer**: Business logic
- **Repository Layer**: Data access
- **Model Layer**: JPA entities with validation and auditing

## Future Enhancements
- JWT Authentication
- User management with DB
- Email notifications
- Caching (Redis)
- Docker deployment
- CI/CD pipeline
