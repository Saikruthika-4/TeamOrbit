package com.example.backend.repository;

import com.example.backend.model.WatchHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WatchHistoryRepository extends JpaRepository<WatchHistory, Long> {
    List<WatchHistory> findByEmployeeIdOrderByLastWatchedDesc(Long employeeId);
    Optional<WatchHistory> findByEmployeeIdAndVideoUrl(Long employeeId, String videoUrl);
}
