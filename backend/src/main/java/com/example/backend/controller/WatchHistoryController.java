package com.example.backend.controller;

import com.example.backend.model.WatchHistory;
import com.example.backend.repository.WatchHistoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/learning/history")
@CrossOrigin(origins = "http://localhost:5173")
public class WatchHistoryController {

    private final WatchHistoryRepository watchHistoryRepository;

    public WatchHistoryController(WatchHistoryRepository watchHistoryRepository) {
        this.watchHistoryRepository = watchHistoryRepository;
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveProgress(@RequestBody WatchHistory history) {
        Optional<WatchHistory> existing = watchHistoryRepository.findByEmployeeIdAndVideoUrl(
                history.getEmployeeId(), history.getVideoUrl());

        WatchHistory toSave;
        if (existing.isPresent()) {
            toSave = existing.get();
            toSave.setLastTimestamp(history.getLastTimestamp());
            toSave.setLastWatched(LocalDateTime.now());
            if (history.getVideoTitle() != null) toSave.setVideoTitle(history.getVideoTitle());
        } else {
            toSave = history;
            toSave.setLastWatched(LocalDateTime.now());
        }

        return ResponseEntity.ok(watchHistoryRepository.save(toSave));
    }

    @GetMapping("/{employeeId}")
    public List<WatchHistory> getHistory(@PathVariable Long employeeId) {
        return watchHistoryRepository.findByEmployeeIdOrderByLastWatchedDesc(employeeId);
    }
}
