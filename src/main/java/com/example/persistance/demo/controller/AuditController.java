package com.example.persistance.demo.controller;

import com.example.persistance.demo.entity.AuditEntry;
import com.example.persistance.demo.service.AuditService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/audits")
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @GetMapping
    public List<AuditEntry> getAllAudits(@RequestParam(value = "endpoint", required = false) String endpoint) {
        if (endpoint != null && !endpoint.isEmpty()) {
            return auditService.findByEndpoint(endpoint);
        } else {
            return auditService.findAll();
        }
    }

    @GetMapping("/{id}")
    public AuditEntry getAudit(@PathVariable Long id) {
        return auditService.findAll().stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}

