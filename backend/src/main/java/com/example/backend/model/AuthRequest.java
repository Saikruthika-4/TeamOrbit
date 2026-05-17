package com.example.backend.model;

public class AuthRequest {

    private String name;
    private String email;
    private String password;
    private String role;
    private String employeeIdCode;
    private String department;
    private String skillsList;

    public AuthRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getEmployeeIdCode() { return employeeIdCode; }
    public void setEmployeeIdCode(String employeeIdCode) { this.employeeIdCode = employeeIdCode; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getSkillsList() { return skillsList; }
    public void setSkillsList(String skillsList) { this.skillsList = skillsList; }
}
