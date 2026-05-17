package com.example.backend.controller;

import com.example.backend.model.WorkLog;
import com.example.backend.model.WorkLogRequest;
import com.example.backend.service.WorkTrackingService;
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
@RequestMapping("/api/work")
public class WorkTrackingController {

    private final WorkTrackingService workTrackingService;

    public WorkTrackingController(WorkTrackingService workTrackingService) {
        this.workTrackingService = workTrackingService;
    }

    @PostMapping
    public ResponseEntity<?> addWorkLog(@RequestBody WorkLogRequest request) {
        try {
            WorkLog created = workTrackingService.addWorkLog(request);
            return ResponseEntity.ok(created);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
        }
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<?> getWorkLogs(@PathVariable Long employeeId) {
        try {
            List<WorkLog> logs = workTrackingService.getWorkLogs(employeeId);
            return ResponseEntity.ok(logs);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
        }
    }

    @GetMapping("/{employeeId}/stats")
    public ResponseEntity<?> getProductivityStats(@PathVariable Long employeeId) {
        try {
            return ResponseEntity.ok(workTrackingService.getProductivityStats(employeeId));
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
        }
    }
}
