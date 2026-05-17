package com.example.backend.service;

import com.example.backend.model.Learning;
import com.example.backend.model.LearningRequest;
import com.example.backend.repository.EmployeeRepository;
import com.example.backend.repository.LearningRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LearningService {

    private final LearningRepository learningRepository;
    private final EmployeeRepository employeeRepository;

    public LearningService(LearningRepository learningRepository, EmployeeRepository employeeRepository) {
        this.learningRepository = learningRepository;
        this.employeeRepository = employeeRepository;
    }

    public Learning addLearning(LearningRequest request) {
        if (request.getEmployeeId() == null) {
            throw new IllegalArgumentException("employeeId is required");
        }
        if (request.getPlatformName() == null || request.getPlatformName().isBlank()) {
            throw new IllegalArgumentException("platformName is required");
        }
        if (request.getCourseName() == null || request.getCourseName().isBlank()) {
            throw new IllegalArgumentException("courseName is required");
        }
        if (request.getProgress() == null || request.getProgress() < 0 || request.getProgress() > 100) {
            throw new IllegalArgumentException("progress must be between 0 and 100");
        }

        employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));

        // Check if this course already exists for the employee
        List<Learning> existingLearnings = learningRepository.findByEmployeeId(request.getEmployeeId());
        Learning learning = existingLearnings.stream()
                .filter(l -> l.getCourseName().equalsIgnoreCase(request.getCourseName().trim()))
                .findFirst()
                .orElse(new Learning());

        learning.setEmployeeId(request.getEmployeeId());
        learning.setPlatformName(request.getPlatformName().trim());
        learning.setCourseName(request.getCourseName().trim());
        learning.setProgress(request.getProgress());
        if (request.getLastWatchedTimestamp() != null) {
            learning.setLastWatchedTimestamp(request.getLastWatchedTimestamp());
        }

        return learningRepository.save(learning);
    }

    public List<Learning> getLearnings(Long employeeId) {
        employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        return learningRepository.findByEmployeeId(employeeId);
    }
}
