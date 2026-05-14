package com.aimachines.hrsystem.service;
import java.util.UUID;

import com.aimachines.hrsystem.dto.EmployeeRequestDTO;
import com.aimachines.hrsystem.entity.Employee;

import java.util.List;

public interface EmployeeService { Employee createEmployee(Employee employee);

    Employee createEmployee(EmployeeRequestDTO dto);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(UUID id);

    Employee updateEmployee(UUID id, Employee employee);
    void deleteEmployee(UUID id);
}