package com.aimachines.hrsystem.repository;

import com.aimachines.hrsystem.entity.Employee;
import com.aimachines.hrsystem.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

    List<Employee> findByNameContainingIgnoreCase(String name);

    List<Employee> findByRole(Role role);
}
