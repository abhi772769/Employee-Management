package com.example.employeemanagement.repository;

import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.model.Employee;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    private Department department;
    private Employee employee1;
    private Employee employee2;

    @BeforeEach
    public void setUp() {
        // Clean up before each test
        employeeRepository.deleteAll();
        departmentRepository.deleteAll();
        
        // Create and persist a department
        department = new Department();
        department.setName("IT");
        department.setCreatedDate(LocalDateTime.now());
        department.setLastModifiedDate(LocalDateTime.now());
        department = departmentRepository.save(department);

        // Create and persist employees
        employee1 = new Employee();
        employee1.setFirstName("John");
        employee1.setLastName("Doe");
        employee1.setEmail("john.doe@example.com");
        employee1.setSalary(50000.0);
        employee1.setDepartment(department);
        employee1.setCreatedDate(LocalDateTime.now());
        employee1.setLastModifiedDate(LocalDateTime.now());
        employee1 = employeeRepository.save(employee1);

        employee2 = new Employee();
        employee2.setFirstName("Jane");
        employee2.setLastName("Smith");
        employee2.setEmail("jane.smith@example.com");
        employee2.setSalary(60000.0);
        employee2.setDepartment(department);
        employee2.setCreatedDate(LocalDateTime.now());
        employee2.setLastModifiedDate(LocalDateTime.now());
        employee2 = employeeRepository.save(employee2);
    }

    @AfterEach
    public void tearDown() {
        employeeRepository.deleteAll();
        departmentRepository.deleteAll();
    }

    @Test
    public void testFindByEmail() {
        // Act
        Optional<Employee> found = employeeRepository.findByEmail("john.doe@example.com");

        // Assert
        assertTrue(found.isPresent());
        assertEquals("John", found.get().getFirstName());
        assertEquals("Doe", found.get().getLastName());
    }

    @Test
    public void testFindByEmailNotFound() {
        // Act
        Optional<Employee> found = employeeRepository.findByEmail("notfound@example.com");

        // Assert
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindBySalaryGreaterThan() {
        // Act
        List<Employee> employees = employeeRepository.findBySalaryGreaterThan(55000.0);

        // Assert
        assertEquals(1, employees.size());
        assertEquals("Jane", employees.get(0).getFirstName());
    }

    @Test
    public void testFindBySalaryGreaterThanNoResults() {
        // Act
        List<Employee> employees = employeeRepository.findBySalaryGreaterThan(70000.0);

        // Assert
        assertTrue(employees.isEmpty());
    }
}
