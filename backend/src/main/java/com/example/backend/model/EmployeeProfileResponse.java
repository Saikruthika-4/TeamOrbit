package com.example.backend.model;

public class EmployeeProfileResponse {

    private String message;
    private Long id;
    private String name;
    private String email;
    private String role;
    private String teamName;
    private String teamLeadName;
    private String bondPeriod;
    private Integer salary;
    private String projectName;
    private Integer teamSize;

    public EmployeeProfileResponse() {
    }

    public EmployeeProfileResponse(String message) {
        this.message = message;
    }

    public EmployeeProfileResponse(String message, Employee employee) {
        this.message = message;
        this.id = employee.getId();
        this.name = employee.getName();
        this.email = employee.getEmail();
        this.role = employee.getRole();
        this.teamName = employee.getTeamName();
        this.teamLeadName = employee.getTeamLeadName();
        this.bondPeriod = employee.getBondPeriod();
        this.salary = employee.getSalary();
        this.projectName = employee.getProjectName();
        this.teamSize = employee.getTeamSize();
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }

    public String getTeamLeadName() { return teamLeadName; }
    public void setTeamLeadName(String teamLeadName) { this.teamLeadName = teamLeadName; }

    public String getBondPeriod() { return bondPeriod; }
    public void setBondPeriod(String bondPeriod) { this.bondPeriod = bondPeriod; }

    public Integer getSalary() { return salary; }
    public void setSalary(Integer salary) { this.salary = salary; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public Integer getTeamSize() { return teamSize; }
    public void setTeamSize(Integer teamSize) { this.teamSize = teamSize; }
}
