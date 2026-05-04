package com.example.backend.repository;

import com.example.backend.model.TimeLog;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TimeLogRepository {

    private final Map<Long, List<TimeLog>> logsByEmployeeId = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public TimeLog save(TimeLog log) {
        if (log.getId() == null) {
            log.setId(idCounter.getAndIncrement());
        }

        List<TimeLog> employeeLogs = logsByEmployeeId.computeIfAbsent(log.getEmployeeId(), key -> new ArrayList<>());
        employeeLogs.removeIf(existingLog -> existingLog.getId().equals(log.getId()));
        employeeLogs.add(log);
        return log;
    }

    public Optional<TimeLog> findOpenLogByEmployeeId(Long employeeId) {
        List<TimeLog> employeeLogs = logsByEmployeeId.getOrDefault(employeeId, List.of());
        return employeeLogs.stream()
                .filter(log -> log.getLogoutTime() == null)
                .max(Comparator.comparing(TimeLog::getLoginTime));
    }

    public List<TimeLog> findByEmployeeId(Long employeeId) {
        List<TimeLog> employeeLogs = new ArrayList<>(logsByEmployeeId.getOrDefault(employeeId, List.of()));
        employeeLogs.sort(Comparator.comparing(TimeLog::getLoginTime).reversed());
        return employeeLogs;
    }
}
