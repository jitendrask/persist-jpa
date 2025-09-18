package com.example.persistance.demo.service;

import com.example.persistance.demo.model.EmployeeDTO;
import com.example.persistance.demo.entity.Employee;
import com.example.persistance.demo.exception.ResourceNotFoundException;
import com.example.persistance.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    private Employee toEntity(EmployeeDTO dto) {
        Employee e = new Employee();
        e.setFirstName(dto.firstName());
        e.setLastName(dto.lastName());
        e.setEmail(dto.email());
        e.setDepartment(dto.department());
        e.setSalary(dto.salary());
        return e;
    }

    private EmployeeDTO toDto(Employee e) {
        return new EmployeeDTO(e.getId(),
                e.getFirstName(),
                e.getLastName(),
                e.getEmail(),
                e.getDepartment(),
                e.getSalary());
    }

    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        Employee saved = employeeRepository.save(toEntity(dto));
        return toDto(saved);
    }

    public EmployeeDTO getEmployee(Long id) {
        Employee e = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
        return toDto(e);
    }

}
