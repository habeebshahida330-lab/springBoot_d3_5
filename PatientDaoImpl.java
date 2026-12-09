package com.example.demo.dao;

import com.example.demo.model.Patient;
import com.example.demo.repository.PatientRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PatientDaoImpl implements PatientDao {

    private final PatientRepository patientRepository;

    public PatientDaoImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public Patient save(Patient patient) {
        return patientRepository.save(patient);
    }

    @Override
    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    @Override
    public Optional<Patient> findById(Long id) {
        return patientRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        patientRepository.deleteById(id);
    }

    @Override
    public List<Patient> findByDoctorName(String doctorName) {
        return patientRepository.findByDoctorNameContainingIgnoreCase(doctorName);
    }

    @Override
    public List<Patient> findByDisease(String disease) {
        return patientRepository.findByDiseaseContainingIgnoreCase(disease);
    }

    @Override
    public List<Patient> findAboveAge(int age) {
        return patientRepository.findByAgeGreaterThan(age);
    }
}
