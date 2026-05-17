package com.example.backend.service;

import com.example.backend.model.Employee;
import com.example.backend.model.EmployeeProfileResponse;
import com.example.backend.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeProfileResponse getProfile(String email) {
        Employee employee = employeeRepository.findByEmail(email.trim().toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Employee profile not found"));

        return new EmployeeProfileResponse("Profile fetched successfully", employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public void updateTheme(Long id, String theme) {
        Employee emp = employeeRepository.findById(id).orElseThrow();
        emp.setThemePreference(theme);
        employeeRepository.save(emp);
    }
}
