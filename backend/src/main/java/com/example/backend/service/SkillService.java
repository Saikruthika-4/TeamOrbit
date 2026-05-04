package com.example.backend.service;

import com.example.backend.model.Skill;
import com.example.backend.model.SkillRequest;
import com.example.backend.repository.EmployeeRepository;
import com.example.backend.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SkillService {

    private final SkillRepository skillRepository;
    private final EmployeeRepository employeeRepository;

    public SkillService(SkillRepository skillRepository, EmployeeRepository employeeRepository) {
        this.skillRepository = skillRepository;
        this.employeeRepository = employeeRepository;
    }

    public Skill addSkill(SkillRequest request) {
        if (request.getEmployeeId() == null) {
            throw new IllegalArgumentException("employeeId is required");
        }
        if (request.getSkillName() == null || request.getSkillName().isBlank()) {
            throw new IllegalArgumentException("skillName is required");
        }
        if (request.getLevel() == null || request.getLevel().isBlank()) {
            throw new IllegalArgumentException("level is required");
        }

        employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));

        LocalDate updated = (request.getLastUpdated() == null || request.getLastUpdated().isBlank())
                ? LocalDate.now()
                : LocalDate.parse(request.getLastUpdated());

        Skill skill = new Skill();
        skill.setEmployeeId(request.getEmployeeId());
        skill.setSkillName(request.getSkillName().trim());
        skill.setLevel(request.getLevel().trim());
        skill.setLastUpdated(updated);

        return skillRepository.save(skill);
    }

    public List<Skill> getSkills(Long employeeId) {
        employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        return skillRepository.findByEmployeeId(employeeId);
    }
}
