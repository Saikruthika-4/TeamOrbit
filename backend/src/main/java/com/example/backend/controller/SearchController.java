package com.example.backend.controller;

import com.example.backend.model.Employee;
import com.example.backend.repository.EmployeeRepository;
import com.example.backend.repository.SkillRepository;
import com.example.backend.repository.LearningRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/search")
@CrossOrigin(origins = "http://localhost:5173")
public class SearchController {

    private final EmployeeRepository employeeRepository;
    private final SkillRepository skillRepository;
    private final LearningRepository learningRepository;

    public SearchController(EmployeeRepository employeeRepository, SkillRepository skillRepository, LearningRepository learningRepository) {
        this.employeeRepository = employeeRepository;
        this.skillRepository = skillRepository;
        this.learningRepository = learningRepository;
    }

    @GetMapping
    public java.util.Map<String, List<?>> search(@RequestParam String q) {
        String query = q.toLowerCase();
        
        List<Employee> employees = employeeRepository.findAll().stream()
                .filter(e -> 
                    e.getName().toLowerCase().contains(query) ||
                    (e.getTeamLeadName() != null && e.getTeamLeadName().toLowerCase().contains(query)) ||
                    (e.getTeamName() != null && e.getTeamName().toLowerCase().contains(query)) ||
                    (e.getProjectName() != null && e.getProjectName().toLowerCase().contains(query))
                )
                .collect(Collectors.toList());

        List<com.example.backend.model.Skill> skills = skillRepository.findAll().stream()
                .filter(s -> s.getSkillName().toLowerCase().contains(query))
                .collect(Collectors.toList());

        List<com.example.backend.model.Learning> courses = learningRepository.findAll().stream()
                .filter(c -> c.getCourseName().toLowerCase().contains(query) || c.getPlatformName().toLowerCase().contains(query))
                .collect(Collectors.toList());

        java.util.Map<String, List<?>> results = new java.util.HashMap<>();
        results.put("employees", employees);
        results.put("skills", skills);
        results.put("courses", courses);
        
        return results;
    }
}
