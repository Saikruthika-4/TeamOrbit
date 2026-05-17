package com.example.backend.repository;

import com.example.backend.model.TimeLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TimeLogRepository extends JpaRepository<TimeLog, Long> {
    List<TimeLog> findByEmployeeId(Long employeeId);
    
    default Optional<TimeLog> findOpenLogByEmployeeId(Long employeeId) {
        return findByEmployeeId(employeeId).stream()
                .filter(log -> log.getLogoutTime() == null)
                .findFirst();
    }
}
