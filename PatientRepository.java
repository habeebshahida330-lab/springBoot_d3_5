package com.example.demo.repository;

import com.example.demo.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByDoctorNameContainingIgnoreCase(String doctorName);
    List<Patient> findByDiseaseContainingIgnoreCase(String disease);
    List<Patient> findByAgeGreaterThan(int age);
}
