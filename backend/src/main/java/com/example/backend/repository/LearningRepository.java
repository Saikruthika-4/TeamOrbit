package com.example.backend.repository;

import com.example.backend.model.Learning;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class LearningRepository {

    private final Map<Long, List<Learning>> learningByEmployeeId = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Learning save(Learning learning) {
        if (learning.getId() == null) {
            learning.setId(idCounter.getAndIncrement());
        }

        List<Learning> learnings = learningByEmployeeId.computeIfAbsent(learning.getEmployeeId(), key -> new ArrayList<>());
        learnings.add(learning);
        return learning;
    }

    public List<Learning> findByEmployeeId(Long employeeId) {
        List<Learning> learnings = new ArrayList<>(learningByEmployeeId.getOrDefault(employeeId, List.of()));
        learnings.sort(Comparator.comparing(Learning::getId).reversed());
        return learnings;
    }
}
