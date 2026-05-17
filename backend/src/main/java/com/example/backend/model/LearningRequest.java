package com.example.backend.model;

public class LearningRequest {

    private Long employeeId;
    private String platformName;
    private String courseName;
    private Integer progress;
    private Integer lastWatchedTimestamp;

    public LearningRequest() {
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Integer getProgress() {
        return progress;
    }

    public void setProgress(Integer progress) {
        this.progress = progress;
    }

    public Integer getLastWatchedTimestamp() {
        return lastWatchedTimestamp;
    }

    public void setLastWatchedTimestamp(Integer lastWatchedTimestamp) {
        this.lastWatchedTimestamp = lastWatchedTimestamp;
    }
}
