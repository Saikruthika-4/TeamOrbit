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
    private String teamSize;
    private String employeeIdCode;
    private String department;
    private String themePreference;
    private String skillsList;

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
        this.employeeIdCode = employee.getEmployeeIdCode();
        this.department = employee.getDepartment();
        this.themePreference = employee.getThemePreference();
        this.skillsList = employee.getSkillsList();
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

    public String getTeamSize() { return teamSize; }
    public void setTeamSize(String teamSize) { this.teamSize = teamSize; }

    public String getEmployeeIdCode() { return employeeIdCode; }
    public void setEmployeeIdCode(String employeeIdCode) { this.employeeIdCode = employeeIdCode; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getThemePreference() { return themePreference; }
    public void setThemePreference(String themePreference) { this.themePreference = themePreference; }

    public String getSkillsList() { return skillsList; }
    public void setSkillsList(String skillsList) { this.skillsList = skillsList; }
}
