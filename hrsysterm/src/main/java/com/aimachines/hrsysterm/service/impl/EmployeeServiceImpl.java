package com.aimachines.hrsystem.service.impl;

import com.aimachines.hrsystem.dto.EmployeeRequestDTO;
import com.aimachines.hrsystem.entity.Employee;
import com.aimachines.hrsystem.entity.Employee;
import com.aimachines.hrsystem.repository.EmployeeRepository;
import com.aimachines.hrsystem.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee getEmployeeById(UUID id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @Override
    public Employee updateEmployee(UUID id, Employee employee) {

        Employee existingEmployee =
                employeeRepository.findById(id).orElse(null);

        if (existingEmployee != null) {

            existingEmployee.setName(employee.getName());
            existingEmployee.setEmail(employee.getEmail());
            existingEmployee.setGender(employee.getGender());
            existingEmployee.setTeam(employee.getTeam());
            existingEmployee.setRole(employee.getRole());
            existingEmployee.setBirthDate(employee.getBirthDate());
            existingEmployee.setPosition(employee.getPosition());
            existingEmployee.setRecruitmentDate(employee.getRecruitmentDate());
            existingEmployee.setSalary(employee.getSalary());

            return employeeRepository.save(existingEmployee);
        }

        return null;
    }

    @Override
    public Employee createEmployee(EmployeeRequestDTO dto) {

        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setGender(dto.getGender());
        employee.setTeam(dto.getTeam());
        employee.setRole(dto.getRole());
        employee.setBirthDate(dto.getBirthDate());
        employee.setPosition(dto.getPosition());
        employee.setRecruitmentDate(dto.getRecruitmentDate());
        employee.setSalary(dto.getSalary());

        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(UUID id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }


    }