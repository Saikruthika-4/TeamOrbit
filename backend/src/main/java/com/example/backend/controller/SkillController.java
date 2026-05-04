package com.example.backend.controller;

import com.example.backend.model.Skill;
import com.example.backend.model.SkillRequest;
import com.example.backend.service.SkillService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/skill")
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @PostMapping
    public ResponseEntity<?> addSkill(@RequestBody SkillRequest request) {
        try {
            Skill created = skillService.addSkill(request);
            return ResponseEntity.ok(created);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
        }
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<?> getSkills(@PathVariable Long employeeId) {
        try {
            List<Skill> skills = skillService.getSkills(employeeId);
            return ResponseEntity.ok(skills);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
        }
    }
}
