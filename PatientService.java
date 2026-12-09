package com.example.demo.service;

import com.example.demo.model.Patient;

import java.time.LocalDate;
import java.util.List;

public interface PatientService {
    Patient registerPatient(Patient patient);
    List<Patient> getAllPatients();
    Patient getPatientById(Long id);
    Patient updatePatient(Long id, Patient patient);
    void deletePatient(Long id);
    List<Patient> getPatientsByDoctor(String doctorName);
    List<Patient> getPatientsByDisease(String disease);
    List<Patient> getPatientsAbove60();
    Patient updateAdmissionDetails(Long id, LocalDate admissionDate);
}
