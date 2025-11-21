package com.example.employeemanagement.service;

import com.example.employeemanagement.exception.ResourceNotFoundException;
import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.repository.DepartmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentService departmentService;

    private Department department;

    @BeforeEach
    public void setUp() {
        department = new Department();
        department.setId(1L);
        department.setName("IT");
    }

    @Test
    public void testGetAllDepartments() {
        // Arrange
        List<Department> departments = new ArrayList<>();
        departments.add(department);
        Page<Department> departmentPage = new PageImpl<>(departments);
        Pageable pageable = PageRequest.of(0, 10);
        
        when(departmentRepository.findAll(pageable)).thenReturn(departmentPage);

        // Act
        Page<Department> result = departmentService.getAllDepartments(pageable);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        assertEquals("IT", result.getContent().get(0).getName());
        verify(departmentRepository, times(1)).findAll(pageable);
    }

    @Test
    public void testGetDepartmentById() {
        // Arrange
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));

        // Act
        Optional<Department> result = departmentService.getDepartmentById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals("IT", result.get().getName());
        verify(departmentRepository, times(1)).findById(1L);
    }

    @Test
    public void testAddDepartment() {
        // Arrange
        when(departmentRepository.save(any(Department.class))).thenReturn(department);

        // Act
        Department result = departmentService.addDepartment(department);

        // Assert
        assertNotNull(result);
        assertEquals("IT", result.getName());
        verify(departmentRepository, times(1)).save(any(Department.class));
    }

    @Test
    public void testUpdateDepartment() {
        // Arrange
        Department updatedDepartment = new Department();
        updatedDepartment.setName("HR");

        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
        when(departmentRepository.save(any(Department.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Department result = departmentService.updateDepartment(1L, updatedDepartment);

        // Assert
        assertNotNull(result);
        assertEquals("HR", result.getName());
        verify(departmentRepository, times(1)).findById(1L);
        verify(departmentRepository, times(1)).save(any(Department.class));
    }

    @Test
    public void testUpdateDepartmentNotFound() {
        // Arrange
        when(departmentRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> {
            departmentService.updateDepartment(1L, department);
        });
    }

    @Test
    public void testDeleteDepartment() {
        // Arrange
        doNothing().when(departmentRepository).deleteById(1L);

        // Act
        departmentService.deleteDepartment(1L);

        // Assert
        verify(departmentRepository, times(1)).deleteById(1L);
    }
}
