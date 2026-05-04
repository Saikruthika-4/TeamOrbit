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
            Employee sanitized = new Employee(
                emp.getId(), emp.getName(), emp.getEmail(), null, emp.getRole(),
                emp.getTeamName(), emp.getTeamLeadName(), emp.getBondPeriod(), emp.getSalary(),
                emp.getProjectName(), emp.getTeamSize()
            );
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
                if (salary != null && (salary < 50000 || salary > 400000)) {
                    return ResponseEntity.badRequest().body(Map.of("message", "Salary must be between 50,000 and 4,00,000"));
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
            try {
                Object tsObj = updates.get("teamSize");
                Integer ts = tsObj != null ? Integer.parseInt(tsObj.toString()) : null;
                emp.setTeamSize(ts);
            } catch (NumberFormatException e) { }
        }

        employeeRepository.save(emp);

        return ResponseEntity.ok(Map.of("message", "Employee updated successfully", "employee", new Employee(
            emp.getId(), emp.getName(), emp.getEmail(), null, emp.getRole(),
            emp.getTeamName(), emp.getTeamLeadName(), emp.getBondPeriod(), emp.getSalary(),
            emp.getProjectName(), emp.getTeamSize()
        )));
    }
}
