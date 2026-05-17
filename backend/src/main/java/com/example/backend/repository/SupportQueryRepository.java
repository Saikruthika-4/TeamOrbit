package com.example.backend.repository;

import com.example.backend.model.SupportQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupportQueryRepository extends JpaRepository<SupportQuery, Long> {
    List<SupportQuery> findByEmployeeId(Long employeeId);
}
