package com.example.backend.controller;

import com.example.backend.model.SupportQuery;
import com.example.backend.service.SupportQueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/queries")
public class SupportQueryController {

    private final SupportQueryService supportQueryService;

    public SupportQueryController(SupportQueryService supportQueryService) {
        this.supportQueryService = supportQueryService;
    }

    @PostMapping
    public ResponseEntity<SupportQuery> createQuery(@RequestBody SupportQuery query) {
        query.setTimestamp(LocalDateTime.now());
        query.setStatus("PENDING");
        return ResponseEntity.ok(supportQueryService.saveQuery(query));
    }

    @GetMapping
    public ResponseEntity<List<SupportQuery>> getAllQueries() {
        return ResponseEntity.ok(supportQueryService.getAllQueries());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<SupportQuery> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(supportQueryService.updateStatus(id, status));
    }
}
