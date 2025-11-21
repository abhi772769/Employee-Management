package com.example.employeemanagement.controller;

import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.model.User;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.repository.UserRepository;
import com.example.employeemanagement.security.AuthRequest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class EmployeeControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    private String adminToken;
    private String userToken;
    private Long employeeId;

    @BeforeEach
    public void setUp() {
        RestAssured.port = port;
        RestAssured.basePath = "/api";

        // Clean up database
        employeeRepository.deleteAll();
        departmentRepository.deleteAll();
        
        // Create test users if they don't exist
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);
        }
        
        if (userRepository.findByUsername("user").isEmpty()) {
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("password"));
            user.setRole("ROLE_USER");
            userRepository.save(user);
        }

        // Get admin token
        AuthRequest adminAuthRequest = new AuthRequest();
        adminAuthRequest.setUsername("admin");
        adminAuthRequest.setPassword("admin");

        Response adminResponse = given()
                .contentType(ContentType.JSON)
                .body(adminAuthRequest)
                .when()
                .post("/auth/login");

        adminToken = adminResponse.jsonPath().getString("token");

        // Get user token
        AuthRequest userAuthRequest = new AuthRequest();
        userAuthRequest.setUsername("user");
        userAuthRequest.setPassword("password");

        Response userResponse = given()
                .contentType(ContentType.JSON)
                .body(userAuthRequest)
                .when()
                .post("/auth/login");

        userToken = userResponse.jsonPath().getString("token");

        // Create test data
        Department department = new Department();
        department.setName("IT");
        department.setCreatedDate(LocalDateTime.now());
        department.setLastModifiedDate(LocalDateTime.now());
        department = departmentRepository.save(department);

        Employee employee = new Employee();
        employee.setFirstName("John");
        employee.setLastName("Doe");
        employee.setEmail("john.doe@example.com");
        employee.setSalary(50000.0);
        employee.setDepartment(department);
        employee.setCreatedDate(LocalDateTime.now());
        employee.setLastModifiedDate(LocalDateTime.now());
        employee = employeeRepository.save(employee);
        employeeId = employee.getId();
    }

    @AfterEach
    public void tearDown() {
        employeeRepository.deleteAll();
        departmentRepository.deleteAll();
    }

    @Test
    public void testGetAllEmployees() {
        given()
            .header("Authorization", "Bearer " + userToken)
            .when()
            .get("/employees")
            .then()
            .statusCode(200)
            .body("content", hasSize(greaterThanOrEqualTo(1)))
            .body("content[0].firstName", equalTo("John"))
            .body("content[0].lastName", equalTo("Doe"));
    }

    @Test
    public void testGetEmployeeById() {
        given()
            .header("Authorization", "Bearer " + userToken)
            .when()
            .get("/employees/" + employeeId)
            .then()
            .statusCode(200)
            .body("firstName", equalTo("John"))
            .body("lastName", equalTo("Doe"))
            .body("email", equalTo("john.doe@example.com"));
    }

    @Test
    public void testGetEmployeeByIdNotFound() {
        given()
            .header("Authorization", "Bearer " + userToken)
            .when()
            .get("/employees/999")
            .then()
            .statusCode(404);
    }

    @Test
    public void testAddEmployee() {
        Department department = departmentRepository.findAll().iterator().next();
        
        Employee newEmployee = new Employee();
        newEmployee.setFirstName("Jane");
        newEmployee.setLastName("Smith");
        newEmployee.setEmail("jane.smith@example.com");
        newEmployee.setSalary(60000.0);
        newEmployee.setDepartment(department);
        newEmployee.setCreatedDate(LocalDateTime.now());
        newEmployee.setLastModifiedDate(LocalDateTime.now());

        given()
            .header("Authorization", "Bearer " + adminToken)
            .contentType(ContentType.JSON)
            .body(newEmployee)
            .when()
            .post("/employees")
            .then()
            .statusCode(200)
            .body("firstName", equalTo("Jane"))
            .body("lastName", equalTo("Smith"))
            .body("email", equalTo("jane.smith@example.com"));
    }

    @Test
    public void testAddEmployeeUnauthorized() {
        Department department = departmentRepository.findAll().iterator().next();
        
        Employee newEmployee = new Employee();
        newEmployee.setFirstName("Jane");
        newEmployee.setLastName("Smith");
        newEmployee.setEmail("jane.smith2@example.com");
        newEmployee.setSalary(60000.0);
        newEmployee.setDepartment(department);
        newEmployee.setCreatedDate(LocalDateTime.now());
        newEmployee.setLastModifiedDate(LocalDateTime.now());

        given()
            .header("Authorization", "Bearer " + userToken) // Using user token instead of admin
            .contentType(ContentType.JSON)
            .body(newEmployee)
            .when()
            .post("/employees")
            .then()
            .statusCode(403);
    }

    @Test
    public void testUpdateEmployee() {
        Employee updatedEmployee = new Employee();
        updatedEmployee.setFirstName("John");
        updatedEmployee.setLastName("Updated");
        updatedEmployee.setEmail("john.updated@example.com");
        updatedEmployee.setSalary(55000.0);
        
        Department department = departmentRepository.findAll().iterator().next();
        updatedEmployee.setDepartment(department);
        updatedEmployee.setCreatedDate(LocalDateTime.now());
        updatedEmployee.setLastModifiedDate(LocalDateTime.now());

        given()
            .header("Authorization", "Bearer " + adminToken)
            .contentType(ContentType.JSON)
            .body(updatedEmployee)
            .when()
            .put("/employees/" + employeeId)
            .then()
            .statusCode(200)
            .body("firstName", equalTo("John"))
            .body("lastName", equalTo("Updated"))
            .body("email", equalTo("john.updated@example.com"))
            .body("salary", equalTo(55000.0f));
    }

    @Test
    public void testDeleteEmployee() {
        given()
            .header("Authorization", "Bearer " + adminToken)
            .when()
            .delete("/employees/" + employeeId)
            .then()
            .statusCode(200);

        // Verify deletion
        given()
            .header("Authorization", "Bearer " + userToken)
            .when()
            .get("/employees/" + employeeId)
            .then()
            .statusCode(404);
    }

    @Test
    public void testGetEmployeeByEmail() {
        given()
            .header("Authorization", "Bearer " + userToken)
            .param("email", "john.doe@example.com")
            .when()
            .get("/employees/search/email")
            .then()
            .statusCode(200)
            .body("firstName", equalTo("John"))
            .body("lastName", equalTo("Doe"));
    }

    @Test
    public void testGetEmployeesWithSalaryGreaterThan() {
        given()
            .header("Authorization", "Bearer " + userToken)
            .param("salary", 40000.0)
            .when()
            .get("/employees/search/salary")
            .then()
            .statusCode(200)
            .body("size()", greaterThanOrEqualTo(1))
            .body("[0].firstName", equalTo("John"));
    }
}
