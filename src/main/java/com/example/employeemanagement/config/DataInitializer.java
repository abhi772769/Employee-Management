package com.example.employeemanagement.config;

import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.model.User;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create users if they don't exist
        createUsers();
        
        // Create sample data
        createSampleData();
    }
    
    private void createUsers() {
        System.out.println("Checking for existing users...");
        
        // Check if admin user exists
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setRole("ROLE_ADMIN");
            admin.setCreatedDate(LocalDateTime.now());
            admin.setLastModifiedDate(LocalDateTime.now());
            userRepository.save(admin);
            System.out.println("Admin user created");
        } else {
            System.out.println("Admin user already exists");
        }

        // Check if regular user exists
        if (userRepository.findByUsername("user").isEmpty()) {
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("password"));
            user.setRole("ROLE_USER");
            user.setCreatedDate(LocalDateTime.now());
            user.setLastModifiedDate(LocalDateTime.now());
            userRepository.save(user);
            System.out.println("Regular user created");
        } else {
            System.out.println("Regular user already exists");
        }
    }
    
    private void createSampleData() {
        // Only create sample data if no departments exist
        if (departmentRepository.count() == 0) {
            System.out.println("Creating sample data...");
            
            // Create departments
            Department itDept = new Department();
            itDept.setName("IT");
            itDept.setCreatedDate(LocalDateTime.now());
            itDept.setLastModifiedDate(LocalDateTime.now());
            itDept = departmentRepository.save(itDept);
            
            Department hrDept = new Department();
            hrDept.setName("HR");
            hrDept.setCreatedDate(LocalDateTime.now());
            hrDept.setLastModifiedDate(LocalDateTime.now());
            hrDept = departmentRepository.save(hrDept);
            
            // Create employees
            Employee employee1 = new Employee();
            employee1.setFirstName("John");
            employee1.setLastName("Doe");
            employee1.setEmail("john.doe@example.com");
            employee1.setSalary(50000.0);
            employee1.setDepartment(itDept);
            employee1.setCreatedDate(LocalDateTime.now());
            employee1.setLastModifiedDate(LocalDateTime.now());
            employeeRepository.save(employee1);
            
            Employee employee2 = new Employee();
            employee2.setFirstName("Jane");
            employee2.setLastName("Smith");
            employee2.setEmail("jane.smith@example.com");
            employee2.setSalary(60000.0);
            employee2.setDepartment(hrDept);
            employee2.setCreatedDate(LocalDateTime.now());
            employee2.setLastModifiedDate(LocalDateTime.now());
            employeeRepository.save(employee2);
            
            System.out.println("Sample data created successfully");
        } else {
            System.out.println("Sample data already exists");
        }
    }
}
