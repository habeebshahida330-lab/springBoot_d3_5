package com.example.demo.controller;

import com.example.demo.model.Patient;
import com.example.demo.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<Patient> registerPatient(@Valid @RequestBody Patient patient) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(patientService.registerPatient(patient));
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id, @Valid @RequestBody Patient patient) {
        return patientService.updatePatient(id, patient);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/doctor/{doctorName}")
    public List<Patient> getPatientsByDoctor(@PathVariable String doctorName) {
        return patientService.getPatientsByDoctor(doctorName);
    }

    @GetMapping("/search/doctor")
    public List<Patient> searchPatientsByDoctor(@RequestParam String name) {
        return patientService.getPatientsByDoctor(name);
    }

    @GetMapping("/disease/{disease}")
    public List<Patient> getPatientsByDisease(@PathVariable String disease) {
        return patientService.getPatientsByDisease(disease);
    }

    @GetMapping("/search/disease")
    public List<Patient> searchPatientsByDisease(@RequestParam String name) {
        return patientService.getPatientsByDisease(name);
    }

    @GetMapping("/above-60")
    public List<Patient> getPatientsAbove60() {
        return patientService.getPatientsAbove60();
    }

    @GetMapping("/above60")
    public List<Patient> getPatientsAbove60Alias() {
        return patientService.getPatientsAbove60();
    }

    @PutMapping("/{id}/admission")
    public Patient updateAdmissionDetailsPut(
            @PathVariable Long id,
            @RequestParam("admissionDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate admissionDate) {
        return patientService.updateAdmissionDetails(id, admissionDate);
    }

    @PatchMapping("/{id}/admission")
    public Patient updateAdmissionDetailsPatch(
            @PathVariable Long id,
            @RequestParam("admissionDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate admissionDate) {
        return patientService.updateAdmissionDetails(id, admissionDate);
    }
}
