package com.example.backend.service;

import com.example.backend.model.SupportQuery;
import com.example.backend.repository.SupportQueryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupportQueryService {

    private final SupportQueryRepository supportQueryRepository;

    public SupportQueryService(SupportQueryRepository supportQueryRepository) {
        this.supportQueryRepository = supportQueryRepository;
    }

    public SupportQuery saveQuery(SupportQuery query) {
        return supportQueryRepository.save(query);
    }

    public List<SupportQuery> getAllQueries() {
        return supportQueryRepository.findAll();
    }

    public SupportQuery updateStatus(Long id, String status) {
        SupportQuery query = supportQueryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Query not found"));
        query.setStatus(status);
        return supportQueryRepository.save(query);
    }
}
