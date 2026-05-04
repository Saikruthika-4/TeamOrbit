package com.example.backend.repository;

import com.example.backend.model.WorkLog;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class WorkLogRepository {

    private final Map<Long, List<WorkLog>> logsByEmployee = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public WorkLog save(WorkLog workLog) {
        if (workLog.getId() == null) {
            workLog.setId(idCounter.getAndIncrement());
        }

        List<WorkLog> logs = logsByEmployee.computeIfAbsent(workLog.getEmployeeId(), key -> new ArrayList<>());
        logs.add(workLog);
        return workLog;
    }

    public List<WorkLog> findByEmployeeId(Long employeeId) {
        List<WorkLog> logs = new ArrayList<>(logsByEmployee.getOrDefault(employeeId, List.of()));
        logs.sort(Comparator.comparing(WorkLog::getDate).reversed());
        return logs;
    }
}
