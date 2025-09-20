package com.project.hospitalmanagement.repository;

import com.project.hospitalmanagement.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
