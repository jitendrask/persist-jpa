package com.example.persistance.demo.controller;

import com.example.persistance.demo.entity.AuditEntry;
import com.example.persistance.demo.model.EmployeeDTO;
import com.example.persistance.demo.service.AuditService;
import com.example.persistance.demo.service.EmployeeService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Employees", description = "Employee management APIs")
@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
    private final EmployeeService employeeService;
    private final AuditService auditService;
    private final ObjectMapper objectMapper;

    public EmployeeController(EmployeeService employeeService,
                              AuditService auditService,
                              ObjectMapper objectMapper) {
        this.employeeService = employeeService;
        this.auditService = auditService;
        this.objectMapper = objectMapper;
    }

    @PostMapping("/employees")
    public ResponseEntity<EmployeeDTO> createEmployee(@Validated @RequestBody EmployeeDTO dto) {
        String endpoint = "POST /api/v1/employees";
        AuditEntry audit = new AuditEntry();
        audit.setEndpoint(endpoint);

        try {
            audit.setRequestPayload(objectMapper.writeValueAsString(dto));
        } catch (JsonProcessingException e) {
            audit.setRequestPayload("<<unserializable request>>");
        }

        try {
            EmployeeDTO created = employeeService.createEmployee(dto);
            try {
                audit.setResponsePayload(objectMapper.writeValueAsString(created));
            } catch (JsonProcessingException e) {
                audit.setResponsePayload("<<unserializable response>>");
            }
            audit.setStatus("201");
            auditService.save(audit);
            return ResponseEntity.status(201).body(created);
        } catch (Exception ex) {
            audit.setResponsePayload(ex.getMessage());
            audit.setStatus("ERROR");
            auditService.save(audit);
            throw ex;
        }
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<EmployeeDTO> getEmployee(@PathVariable Long id) {
        String endpoint = "GET /api/v1/employees/" + id;
        AuditEntry audit = new AuditEntry();
        audit.setEndpoint(endpoint);
        audit.setRequestPayload("{\"id\":" + id + "}");

        try {
            EmployeeDTO dto = employeeService.getEmployee(id);
            try {
                audit.setResponsePayload(objectMapper.writeValueAsString(dto));
            } catch (JsonProcessingException e) {
                audit.setResponsePayload("<<unserializable response>>");
            }
            audit.setStatus("200");
            auditService.save(audit);
            return ResponseEntity.ok(dto);
        } catch (Exception ex) {
            audit.setResponsePayload(ex.getMessage());
            audit.setStatus("ERROR");
            auditService.save(audit);
            throw ex;
        }
    }
}
