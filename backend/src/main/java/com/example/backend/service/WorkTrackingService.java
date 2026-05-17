package com.example.backend.service;

import com.example.backend.model.WorkLog;
import com.example.backend.model.WorkLogRequest;
import com.example.backend.repository.EmployeeRepository;
import com.example.backend.repository.WorkLogRepository;
import com.example.backend.util.PerformanceUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WorkTrackingService {

    private final WorkLogRepository workLogRepository;
    private final EmployeeRepository employeeRepository;

    public WorkTrackingService(WorkLogRepository workLogRepository, EmployeeRepository employeeRepository) {
        this.workLogRepository = workLogRepository;
        this.employeeRepository = employeeRepository;
    }

    public WorkLog addWorkLog(WorkLogRequest request) {
        if (request.getEmployeeId() == null) {
            throw new IllegalArgumentException("employeeId is required");
        }
        if (request.getTasksCompleted() == null || request.getTasksCompleted() < 0) {
            throw new IllegalArgumentException("tasksCompleted must be 0 or more");
        }
        if (request.getTotalTasks() == null || request.getTotalTasks() <= 0) {
            throw new IllegalArgumentException("totalTasks must be greater than 0");
        }
        if (request.getTasksCompleted() > request.getTotalTasks()) {
            throw new IllegalArgumentException("tasksCompleted cannot exceed totalTasks");
        }

        employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));

        LocalDate logDate = (request.getDate() == null || request.getDate().isBlank())
                ? LocalDate.now()
                : LocalDate.parse(request.getDate());

        WorkLog workLog = new WorkLog();
        workLog.setEmployeeId(request.getEmployeeId());
        workLog.setDate(logDate);
        workLog.setTasksCompleted(request.getTasksCompleted());
        workLog.setTotalTasks(request.getTotalTasks());
        workLog.setPerformance(PerformanceUtil.calculatePerformance(request.getTasksCompleted(), request.getTotalTasks()));

        return workLogRepository.save(workLog);
    }

    public List<WorkLog> getWorkLogs(Long employeeId) {
        employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        return workLogRepository.findByEmployeeId(employeeId);
    }

    public com.example.backend.model.ProductivityStats getProductivityStats(Long employeeId) {
        LocalDate now = LocalDate.now();
        
        List<WorkLog> allLogs = workLogRepository.findByEmployeeId(employeeId);
        List<WorkLog> dailyLogs = workLogRepository.findByEmployeeIdAndDateAfter(employeeId, now.minusDays(1));
        List<WorkLog> weeklyLogs = workLogRepository.findByEmployeeIdAndDateAfter(employeeId, now.minusWeeks(1));
        List<WorkLog> monthlyLogs = workLogRepository.findByEmployeeIdAndDateAfter(employeeId, now.minusMonths(1));
        List<WorkLog> yearlyLogs = workLogRepository.findByEmployeeIdAndDateAfter(employeeId, now.minusYears(1));

        return new com.example.backend.model.ProductivityStats(
            calculateAverage(dailyLogs),
            calculateAverage(weeklyLogs),
            calculateAverage(monthlyLogs),
            calculateAverage(yearlyLogs),
            calculateAverage(allLogs)
        );
    }

    private double calculateAverage(List<WorkLog> logs) {
        if (logs == null || logs.isEmpty()) return 0.0;
        double totalTasks = logs.stream().mapToDouble(WorkLog::getTotalTasks).sum();
        double completedTasks = logs.stream().mapToDouble(WorkLog::getTasksCompleted).sum();
        if (totalTasks == 0) return 0.0;
        return (completedTasks / totalTasks) * 100.0;
    }
}
