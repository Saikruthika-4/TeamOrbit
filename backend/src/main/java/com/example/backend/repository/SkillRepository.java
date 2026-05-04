package com.example.backend.repository;

import com.example.backend.model.Skill;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class SkillRepository {

    private final Map<Long, List<Skill>> skillsByEmployeeId = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Skill save(Skill skill) {
        if (skill.getId() == null) {
            skill.setId(idCounter.getAndIncrement());
        }

        List<Skill> skills = skillsByEmployeeId.computeIfAbsent(skill.getEmployeeId(), key -> new ArrayList<>());
        skills.add(skill);
        return skill;
    }

    public List<Skill> findByEmployeeId(Long employeeId) {
        List<Skill> skills = new ArrayList<>(skillsByEmployeeId.getOrDefault(employeeId, List.of()));
        skills.sort(Comparator.comparing(Skill::getLastUpdated).reversed());
        return skills;
    }
}
