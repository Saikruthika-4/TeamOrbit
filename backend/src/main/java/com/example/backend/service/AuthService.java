package com.example.backend.service;

import com.example.backend.model.AuthRequest;
import com.example.backend.model.AuthResponse;
import com.example.backend.model.Employee;
import com.example.backend.repository.EmployeeRepository;
import com.example.backend.util.JwtUtils;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final UserDetailsService userDetailsService;

    public AuthService(EmployeeRepository employeeRepository, 
                       PasswordEncoder passwordEncoder,
                       JwtUtils jwtUtils,
                       UserDetailsService userDetailsService) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
        this.userDetailsService = userDetailsService;
    }

    public AuthResponse register(AuthRequest request) {
        String normalizedEmail = request.getEmail().trim().toLowerCase();
        Optional<Employee> existingEmployee = employeeRepository.findByEmail(normalizedEmail);

        if (existingEmployee.isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }

        Employee employee = new Employee();
        employee.setName(request.getName().trim());
        employee.setEmail(normalizedEmail);
        employee.setPassword(passwordEncoder.encode(request.getPassword()));
        employee.setRole(request.getRole() != null ? request.getRole() : "EMPLOYEE");
        employee.setEmployeeIdCode(request.getEmployeeIdCode());
        employee.setDepartment(request.getDepartment());
        employee.setSkillsList(request.getSkillsList());

        Employee savedEmployee = employeeRepository.save(employee);
        String token = jwtUtils.generateToken(userDetailsService.loadUserByUsername(normalizedEmail));
        
        AuthResponse response = new AuthResponse("Registration successful", savedEmployee);
        response.setToken(token);
        return response;
    }

    public AuthResponse login(AuthRequest request) {
        String normalizedEmail = request.getEmail().trim().toLowerCase();

        Employee employee = employeeRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), employee.getPassword())) {
            // Legacy check for plain text password (in case some are not encoded yet)
            if (!request.getPassword().equals(employee.getPassword())) {
                throw new IllegalArgumentException("Invalid email or password");
            }
            // If plain text matches, encode it now for future
            employee.setPassword(passwordEncoder.encode(request.getPassword()));
            employeeRepository.save(employee);
        }

        String token = jwtUtils.generateToken(userDetailsService.loadUserByUsername(normalizedEmail));
        AuthResponse response = new AuthResponse("Login successful", employee);
        response.setToken(token);
        return response;
    }
}
