package com.example.backend.controller;

import com.example.backend.model.Employee;
import com.example.backend.repository.EmployeeRepository;
import com.example.backend.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final EmployeeService employeeService;
    private final EmployeeRepository employeeRepository;

    public AdminController(EmployeeService employeeService, EmployeeRepository employeeRepository) {
        this.employeeService = employeeService;
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/employees")
    public ResponseEntity<?> getAllEmployees(@RequestParam String requesterEmail) {
        if (requesterEmail == null || requesterEmail.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Requester email is required"));
        }

        Optional<Employee> requesterOpt = employeeRepository.findByEmail(requesterEmail.trim().toLowerCase());
        
        if (requesterOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Requester not found"));
        }

        Employee requester = requesterOpt.get();
        if (!"ADMIN".equalsIgnoreCase(requester.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", "Access denied. Admin role required."));
        }

        List<Employee> allEmployees = employeeService.getAllEmployees();
        
        // Exclude passwords from response for security
        List<Employee> sanitizedEmployees = allEmployees.stream().map(emp -> {
            Employee sanitized = new Employee();
            sanitized.setId(emp.getId());
            sanitized.setName(emp.getName());
            sanitized.setEmail(emp.getEmail());
            sanitized.setRole(emp.getRole());
            sanitized.setTeamName(emp.getTeamName());
            sanitized.setTeamLeadName(emp.getTeamLeadName());
            sanitized.setBondPeriod(emp.getBondPeriod());
            sanitized.setSalary(emp.getSalary());
            sanitized.setProjectName(emp.getProjectName());
            sanitized.setTeamSize(emp.getTeamSize());
            sanitized.setEmployeeIdCode(emp.getEmployeeIdCode());
            sanitized.setDepartment(emp.getDepartment());
            sanitized.setThemePreference(emp.getThemePreference());
            sanitized.setSkillsList(emp.getSkillsList());
            return sanitized;
        }).toList();

        Map<String, Object> response = new HashMap<>();
        response.put("employees", sanitizedEmployees);
        response.put("totalCount", sanitizedEmployees.size());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/employee/{id}")
    public ResponseEntity<?> updateEmployeeDetails(@PathVariable Long id, @RequestBody Map<String, Object> updates, @RequestParam String requesterEmail) {
        if (requesterEmail == null || requesterEmail.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Requester email is required"));
        }

        Optional<Employee> requesterOpt = employeeRepository.findByEmail(requesterEmail.trim().toLowerCase());
        
        if (requesterOpt.isEmpty() || !"ADMIN".equalsIgnoreCase(requesterOpt.get().getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", "Access denied."));
        }

        Optional<Employee> empOpt = employeeRepository.findById(id);
        if (empOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Employee not found"));
        }

        Employee emp = empOpt.get();
        
        if (updates.containsKey("salary")) {
            try {
                Object salObj = updates.get("salary");
                Integer salary = salObj != null ? Integer.parseInt(salObj.toString()) : null;
                if (salary != null && (salary < 10000 || salary > 5000000)) {
                    return ResponseEntity.badRequest().body(Map.of("message", "Salary must be between 10,000 and 50,00,000"));
                }
                emp.setSalary(salary);
            } catch (NumberFormatException e) {
                return ResponseEntity.badRequest().body(Map.of("message", "Invalid salary format"));
            }
        }
        
        if (updates.containsKey("teamName")) emp.setTeamName((String) updates.get("teamName"));
        if (updates.containsKey("teamLeadName")) emp.setTeamLeadName((String) updates.get("teamLeadName"));
        if (updates.containsKey("bondPeriod")) emp.setBondPeriod((String) updates.get("bondPeriod"));
        if (updates.containsKey("projectName")) emp.setProjectName((String) updates.get("projectName"));
        
        if (updates.containsKey("teamSize")) {
            Object tsObj = updates.get("teamSize");
            emp.setTeamSize(tsObj != null ? tsObj.toString() : null);
        }

        employeeRepository.save(emp);

        Employee resp = new Employee();
        resp.setId(emp.getId());
        resp.setName(emp.getName());
        resp.setEmail(emp.getEmail());
        resp.setRole(emp.getRole());
        resp.setTeamName(emp.getTeamName());
        resp.setTeamLeadName(emp.getTeamLeadName());
        resp.setBondPeriod(emp.getBondPeriod());
        resp.setSalary(emp.getSalary());
        resp.setProjectName(emp.getProjectName());
        resp.setTeamSize(emp.getTeamSize());
        resp.setEmployeeIdCode(emp.getEmployeeIdCode());
        resp.setDepartment(emp.getDepartment());

        return ResponseEntity.ok(Map.of("message", "Employee updated successfully", "employee", resp));
    }
}
