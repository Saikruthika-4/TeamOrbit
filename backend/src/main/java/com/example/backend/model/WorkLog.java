package com.example.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "work_logs")
public class WorkLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long employeeId;
    private LocalDate date;
    private Integer tasksCompleted;
    private Integer totalTasks;
    private Double performance;

    public WorkLog() {
    }

    public WorkLog(Long id, Long employeeId, String date, Integer tasksCompleted, Integer totalTasks, Double performance) {
        this.id = id;
        this.employeeId = employeeId;
        try {
            this.date = (date != null) ? LocalDate.parse(date) : LocalDate.now();
        } catch (Exception e) {
            this.date = LocalDate.now();
        }
        this.tasksCompleted = tasksCompleted;
        this.totalTasks = totalTasks;
        this.performance = performance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Integer getTasksCompleted() {
        return tasksCompleted;
    }

    public void setTasksCompleted(Integer tasksCompleted) {
        this.tasksCompleted = tasksCompleted;
    }

    public Integer getTotalTasks() {
        return totalTasks;
    }

    public void setTotalTasks(Integer totalTasks) {
        this.totalTasks = totalTasks;
    }

    public Double getPerformance() {
        return performance;
    }

    public void setPerformance(Double performance) {
        this.performance = performance;
    }
}
