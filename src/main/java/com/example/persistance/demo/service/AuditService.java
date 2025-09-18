package com.example.persistance.demo.service;

import com.example.persistance.demo.entity.AuditEntry;
import com.example.persistance.demo.repository.AuditRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditService {
    private final AuditRepository auditRepository;

    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    public AuditEntry save(AuditEntry entry) {
        return auditRepository.save(entry);
    }

    public List<AuditEntry> findAll() {
        return auditRepository.findAll();
    }

    public List<AuditEntry> findByEndpoint(String endpoint) {
        return auditRepository.findByEndpoint(endpoint);
    }
}

