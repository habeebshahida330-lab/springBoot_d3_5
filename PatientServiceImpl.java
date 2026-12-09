package com.example.demo.service;

import com.example.demo.dao.PatientDao;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Patient;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientDao patientDao;

    public PatientServiceImpl(PatientDao patientDao) {
        this.patientDao = patientDao;
    }

    @Override
    public Patient registerPatient(Patient patient) {
        patient.setPatientId(null);
        return patientDao.save(patient);
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientDao.findAll();
    }

    @Override
    public Patient getPatientById(Long id) {
        return patientDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
    }

    @Override
    public Patient updatePatient(Long id, Patient patient) {
        Patient existing = getPatientById(id);
        existing.setPatientName(patient.getPatientName());
        existing.setAge(patient.getAge());
        existing.setGender(patient.getGender());
        existing.setPhoneNumber(patient.getPhoneNumber());
        existing.setDisease(patient.getDisease());
        existing.setDoctorName(patient.getDoctorName());
        existing.setAdmissionDate(patient.getAdmissionDate());
        return patientDao.save(existing);
    }

    @Override
    public void deletePatient(Long id) {
        getPatientById(id);
        patientDao.deleteById(id);
    }

    @Override
    public List<Patient> getPatientsByDoctor(String doctorName) {
        return patientDao.findByDoctorName(doctorName);
    }

    @Override
    public List<Patient> getPatientsByDisease(String disease) {
        return patientDao.findByDisease(disease);
    }

    @Override
    public List<Patient> getPatientsAbove60() {
        return patientDao.findAboveAge(60);
    }

    @Override
    public Patient updateAdmissionDetails(Long id, LocalDate admissionDate) {
        Patient existing = getPatientById(id);
        existing.setAdmissionDate(admissionDate);
        return patientDao.save(existing);
    }
}
