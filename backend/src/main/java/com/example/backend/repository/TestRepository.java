package com.example.backend.repository;

import com.example.backend.model.TestStatus;
import org.springframework.stereotype.Repository;

@Repository
public class TestRepository {

    public TestStatus getBackendStatus() {
        return new TestStatus("Backend is running");
    }
}
