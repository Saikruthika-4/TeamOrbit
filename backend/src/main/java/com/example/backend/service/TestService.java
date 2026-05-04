package com.example.backend.service;

import com.example.backend.model.TestStatus;
import com.example.backend.repository.TestRepository;
import org.springframework.stereotype.Service;

@Service
public class TestService {

    private final TestRepository testRepository;

    public TestService(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    public TestStatus getStatus() {
        return testRepository.getBackendStatus();
    }
}
