package com.example.persistance.demo.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record EmployeeDTO(Long id, @NotBlank String firstName,
                          String lastName, @Email String email,
                          String department, Double salary) {}
