package com.example.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private String skillName;
    private String level;
    private LocalDate lastUpdated;
    private Integer proficiency;

    public Skill() {
    }

    public Skill(Long id, Long employeeId, String skillName, String level, String lastUpdated) {
        this.id = id;
        this.employeeId = employeeId;
        this.skillName = skillName;
        this.level = level;
        try {
            this.lastUpdated = (lastUpdated != null) ? LocalDate.parse(lastUpdated) : LocalDate.now();
        } catch (Exception e) {
            this.lastUpdated = LocalDate.now();
        }
        this.proficiency = 0;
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

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public LocalDate getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDate lastUpdated) { this.lastUpdated = lastUpdated; }

    public Integer getProficiency() {
        return proficiency;
    }

    public void setProficiency(Integer proficiency) {
        this.proficiency = proficiency;
    }
}
