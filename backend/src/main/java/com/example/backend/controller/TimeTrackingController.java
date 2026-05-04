package com.example.backend.controller;

import com.example.backend.model.TimeActionRequest;
import com.example.backend.model.TimeLog;
import com.example.backend.service.TimeTrackingService;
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
@RequestMapping("/api/time")
public class TimeTrackingController {

    private final TimeTrackingService timeTrackingService;

    public TimeTrackingController(TimeTrackingService timeTrackingService) {
        this.timeTrackingService = timeTrackingService;
    }

    @PostMapping("/start")
    public ResponseEntity<?> startWork(@RequestBody TimeActionRequest request) {
        try {
            if (request.getEmployeeId() == null) {
                return ResponseEntity.badRequest().body(Map.of("message", "employeeId is required"));
            }

            TimeLog timeLog = timeTrackingService.startWork(request.getEmployeeId());
            return ResponseEntity.ok(timeLog);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
        }
    }

    @PostMapping("/end")
    public ResponseEntity<?> endWork(@RequestBody TimeActionRequest request) {
        try {
            if (request.getEmployeeId() == null) {
                return ResponseEntity.badRequest().body(Map.of("message", "employeeId is required"));
            }

            TimeLog timeLog = timeTrackingService.endWork(request.getEmployeeId());
            return ResponseEntity.ok(timeLog);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
        }
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<?> getTimeLogs(@PathVariable Long employeeId) {
        try {
            List<TimeLog> logs = timeTrackingService.getLogs(employeeId);
            return ResponseEntity.ok(logs);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
        }
    }
}
