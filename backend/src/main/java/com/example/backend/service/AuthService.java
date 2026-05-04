package com.example.backend.service;

import com.example.backend.model.AuthRequest;
import com.example.backend.model.AuthResponse;
import com.example.backend.model.Employee;
import com.example.backend.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final EmployeeRepository employeeRepository;

    public AuthService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public AuthResponse register(AuthRequest request) {
        String normalizedEmail = request.getEmail().trim().toLowerCase();
        Optional<Employee> existingEmployee = employeeRepository.findByEmail(normalizedEmail);

        if (existingEmployee.isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }

        Employee employee = new Employee(
                null,
                request.getName().trim(),
                normalizedEmail,
                request.getPassword(),
                "EMPLOYEE" // Force role to EMPLOYEE for normal registrations
        );

        Employee savedEmployee = employeeRepository.save(employee);
        return new AuthResponse("Registration successful", savedEmployee);
    }

    public AuthResponse login(AuthRequest request) {
        String normalizedEmail = request.getEmail().trim().toLowerCase();

        Employee employee = employeeRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!employee.getPassword().equals(request.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        return new AuthResponse("Login successful", employee);
    }
}
