package com.patient.hospital_patients.security.repository;

import com.patient.hospital_patients.security.entities.AppRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolesRepository extends JpaRepository<AppRole,String> {
    AppRole findByRole(String role);
}
