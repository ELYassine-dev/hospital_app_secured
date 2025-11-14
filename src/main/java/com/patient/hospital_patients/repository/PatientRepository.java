package com.patient.hospital_patients.repository;

import com.patient.hospital_patients.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PatientRepository extends JpaRepository<Patient,Long> {
    Page<Patient> findByNameContaining(String search, Pageable pageable);
    Patient findById(long id);
}
