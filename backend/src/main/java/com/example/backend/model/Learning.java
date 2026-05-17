package com.example.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "learnings")
public class Learning {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private String platformName;
    private String courseName;
    private Integer progress;
    private Integer lastWatchedTimestamp; // For resume playback

    public Learning() {}

    public Learning(Long id, Long employeeId, String platformName, String courseName, Integer progress) {
        this.id = id;
        this.employeeId = employeeId;
        this.platformName = platformName;
        this.courseName = courseName;
        this.progress = progress;
        this.lastWatchedTimestamp = 0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public String getPlatformName() { return platformName; }
    public void setPlatformName(String platformName) { this.platformName = platformName; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public Integer getProgress() { return progress; }
    public void setProgress(Integer progress) { this.progress = progress; }

    public Integer getLastWatchedTimestamp() { return lastWatchedTimestamp; }
    public void setLastWatchedTimestamp(Integer lastWatchedTimestamp) { this.lastWatchedTimestamp = lastWatchedTimestamp; }
}
