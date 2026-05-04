package com.example.backend.model;

public class Employee {

    private Long id;
    private String name;
    private String email;
    private String password;
    private String role;
    private String teamName;
    private String teamLeadName;
    private String bondPeriod;
    private Integer salary;
    private String projectName;
    private Integer teamSize;

    public Employee() {
    }

    public Employee(Long id, String name, String email, String password, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public Employee(Long id, String name, String email, String password, String role, String teamName, String teamLeadName, String bondPeriod, Integer salary, String projectName, Integer teamSize) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.teamName = teamName;
        this.teamLeadName = teamLeadName;
        this.bondPeriod = bondPeriod;
        this.salary = salary;
        this.projectName = projectName;
        this.teamSize = teamSize;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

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
