package com.example.backend.repository;

import com.example.backend.model.Learning;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LearningRepository extends JpaRepository<Learning, Long> {
    List<Learning> findByEmployeeId(Long employeeId);
}
