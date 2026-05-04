package com.example.backend.controller;

import com.example.backend.model.Learning;
import com.example.backend.model.LearningRequest;
import com.example.backend.service.LearningService;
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
@RequestMapping("/api/learning")
public class LearningController {

    private final LearningService learningService;

    public LearningController(LearningService learningService) {
        this.learningService = learningService;
    }

    @PostMapping
    public ResponseEntity<?> addLearning(@RequestBody LearningRequest request) {
        try {
            Learning created = learningService.addLearning(request);
            return ResponseEntity.ok(created);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
        }
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<?> getLearnings(@PathVariable Long employeeId) {
        try {
            List<Learning> learnings = learningService.getLearnings(employeeId);
            return ResponseEntity.ok(learnings);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
        }
    }
}
