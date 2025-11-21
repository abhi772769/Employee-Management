package com.example.employeemanagement.repository;

import com.example.employeemanagement.model.Department;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Simple test to verify repository functionality
 */
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestPropertySource(locations = "classpath:application-test.properties")
public class SimpleDepartmentRepositoryTest {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Test
    public void testSaveDepartment() {
        // Create a department
        Department department = new Department();
        department.setName("Test Department");
        department.setCreatedDate(LocalDateTime.now());
        department.setLastModifiedDate(LocalDateTime.now());
        
        // Save it
        Department savedDepartment = departmentRepository.save(department);
        
        // Verify it was saved
        assertNotNull(savedDepartment.getId());
        assertEquals("Test Department", savedDepartment.getName());
    }
}
