package com.patient.hospital_patients.security.repository;

import com.patient.hospital_patients.security.entities.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<AppUser,String> {
    AppUser findByUsername(String username);
}
