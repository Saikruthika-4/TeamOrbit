package com.example.backend.service;

import com.example.backend.model.TimeLog;
import com.example.backend.repository.EmployeeRepository;
import com.example.backend.repository.TimeLogRepository;
import com.example.backend.util.TimeDurationUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TimeTrackingService {

    private final TimeLogRepository timeLogRepository;
    private final EmployeeRepository employeeRepository;

    public TimeTrackingService(TimeLogRepository timeLogRepository, EmployeeRepository employeeRepository) {
        this.timeLogRepository = timeLogRepository;
        this.employeeRepository = employeeRepository;
    }

    public TimeLog startWork(Long employeeId) {
        ensureEmployeeExists(employeeId);

        if (timeLogRepository.findOpenLogByEmployeeId(employeeId).isPresent()) {
            throw new IllegalArgumentException("Work session already started");
        }

        TimeLog timeLog = new TimeLog();
        timeLog.setEmployeeId(employeeId);
        timeLog.setLoginTime(LocalDateTime.now());
        timeLog.setTotalDuration("00:00:00");
        return timeLogRepository.save(timeLog);
    }

    public TimeLog endWork(Long employeeId) {
        ensureEmployeeExists(employeeId);

        TimeLog openLog = timeLogRepository.findOpenLogByEmployeeId(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("No active work session found"));

        LocalDateTime logoutTime = LocalDateTime.now();
        openLog.setLogoutTime(logoutTime);
        openLog.setTotalDuration(TimeDurationUtil.calculateDuration(openLog.getLoginTime(), logoutTime));
        return timeLogRepository.save(openLog);
    }

    public List<TimeLog> getLogs(Long employeeId) {
        ensureEmployeeExists(employeeId);
        return timeLogRepository.findByEmployeeId(employeeId);
    }

    private void ensureEmployeeExists(Long employeeId) {
        employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
    }
}
