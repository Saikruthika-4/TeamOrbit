package com.example.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "watch_history")
public class WatchHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long employeeId;

    @Column(nullable = false)
    private String videoUrl;

    private String videoTitle;

    @Column(nullable = false)
    private Integer lastTimestamp; // In seconds

    private LocalDateTime lastWatched;

    public WatchHistory() {
    }

    public WatchHistory(Long employeeId, String videoUrl, String videoTitle, Integer lastTimestamp) {
        this.employeeId = employeeId;
        this.videoUrl = videoUrl;
        this.videoTitle = videoTitle;
        this.lastTimestamp = lastTimestamp;
        this.lastWatched = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    public String getVideoTitle() { return videoTitle; }
    public void setVideoTitle(String videoTitle) { this.videoTitle = videoTitle; }

    public Integer getLastTimestamp() { return lastTimestamp; }
    public void setLastTimestamp(Integer lastTimestamp) { this.lastTimestamp = lastTimestamp; }

    public LocalDateTime getLastWatched() { return lastWatched; }
    public void setLastWatched(LocalDateTime lastWatched) { this.lastWatched = lastWatched; }
}
