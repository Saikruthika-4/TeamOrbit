package com.example.backend.controller;

import com.example.backend.model.EmployeeProfileResponse;
import com.example.backend.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/profile")
    public ResponseEntity<EmployeeProfileResponse> getProfile(@RequestParam String email) {
        try {
            if (email == null || email.isBlank()) {
                return ResponseEntity.badRequest().body(new EmployeeProfileResponse("Email is required"));
            }

            EmployeeProfileResponse response = employeeService.getProfile(email);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.status(404).body(new EmployeeProfileResponse(exception.getMessage()));
        }
    }

    @PutMapping("/{id}/theme")
    public ResponseEntity<?> updateTheme(@PathVariable Long id, @RequestParam String theme) {
        employeeService.updateTheme(id, theme);
        return ResponseEntity.ok().build();
    }
}
