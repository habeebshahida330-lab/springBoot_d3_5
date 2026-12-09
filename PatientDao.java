package com.example.demo.dao;

import com.example.demo.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientDao {
    Patient save(Patient patient);
    List<Patient> findAll();
    Optional<Patient> findById(Long id);
    void deleteById(Long id);
    List<Patient> findByDoctorName(String doctorName);
    List<Patient> findByDisease(String disease);
    List<Patient> findAboveAge(int age);
}
