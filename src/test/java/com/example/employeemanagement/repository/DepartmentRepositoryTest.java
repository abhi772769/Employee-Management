package com.example.employeemanagement.repository;

import com.example.employeemanagement.model.Department;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class DepartmentRepositoryTest {

    @Autowired
    private DepartmentRepository departmentRepository;

    private Department createDepartment(String name) {
        Department department = new Department();
        department.setName(name);
        department.setCreatedDate(LocalDateTime.now());
        department.setLastModifiedDate(LocalDateTime.now());
        return departmentRepository.save(department);
    }

    @AfterEach
    public void tearDown() {
        departmentRepository.deleteAll();
    }

    @Test
    public void testFindById() {
        // Arrange
        Department department = createDepartment("IT");
        
        // Act
        Optional<Department> found = departmentRepository.findById(department.getId());

        // Assert
        assertTrue(found.isPresent());
        assertEquals("IT", found.get().getName());
    }

    @Test
    public void testFindByIdNotFound() {
        // Act
        Optional<Department> found = departmentRepository.findById(999L);

        // Assert
        assertFalse(found.isPresent());
    }

    @Test
    public void testSaveDepartment() {
        // Arrange
        Department department = new Department();
        department.setName("Finance");
        department.setCreatedDate(LocalDateTime.now());
        department.setLastModifiedDate(LocalDateTime.now());

        // Act
        Department saved = departmentRepository.save(department);

        // Assert
        assertNotNull(saved.getId());
        assertEquals("Finance", saved.getName());
    }

    @Test
    public void testDeleteDepartment() {
        // Arrange
        Department department = createDepartment("HR");
        
        // Act
        departmentRepository.deleteById(department.getId());
        Optional<Department> found = departmentRepository.findById(department.getId());

        // Assert
        assertFalse(found.isPresent());
    }
}
