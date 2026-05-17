package com.example.backend.repository;

import com.example.backend.model.WorkLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkLogRepository extends JpaRepository<WorkLog, Long> {
    List<WorkLog> findByEmployeeId(Long employeeId);
    List<WorkLog> findByEmployeeIdAndDateAfter(Long employeeId, java.time.LocalDate date);
}
