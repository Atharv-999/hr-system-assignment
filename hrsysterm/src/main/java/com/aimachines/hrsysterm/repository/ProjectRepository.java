package com.aimachines.hrsystem.repository;

import com.aimachines.hrsystem.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProjectRepository extends JpaRepository<Project, UUID> {
}
