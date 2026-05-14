package com.aimachines.hrsystem.dto;

import com.aimachines.hrsystem.entity.Role;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EmployeeRequestDTO {

    private String name;

    private String email;

    private String gender;

    private String team;

    private Role role;

    private LocalDate birthDate;

    private String position;

    private LocalDate recruitmentDate;

    private Double salary;
}
