package com.example.demo.controller;

import com.example.demo.model.JobApplication;
import com.example.demo.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {
    private final JobApplicationService service;
    public JobApplicationController(JobApplicationService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<JobApplication> submitApplication(@Valid @RequestBody JobApplication application) { return ResponseEntity.status(HttpStatus.CREATED).body(service.submitApplication(application)); }
    @GetMapping
    public List<JobApplication> getAllApplications() { return service.getAllApplications(); }
    @GetMapping("/{id}")
    public JobApplication getApplicationById(@PathVariable Long id) { return service.getApplicationById(id); }
    @PutMapping("/{id}")
    public JobApplication updateApplication(@PathVariable Long id, @Valid @RequestBody JobApplication application) { return service.updateApplication(id, application); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) { service.deleteApplication(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/job-role/{jobRole}")
    public List<JobApplication> getByJobRole(@PathVariable String jobRole) { return service.getByJobRole(jobRole); }
    @GetMapping("/search/job-role")
    public List<JobApplication> searchByJobRole(@RequestParam String name) { return service.getByJobRole(name); }
    @GetMapping("/qualification/{qualification}")
    public List<JobApplication> getByQualification(@PathVariable String qualification) { return service.getByQualification(qualification); }
    @GetMapping("/search/qualification")
    public List<JobApplication> searchByQualification(@RequestParam String name) { return service.getByQualification(name); }
    @GetMapping("/experience/above-2")
    public List<JobApplication> getExperienceAbove2() { return service.getExperienceAbove(2); }
    @PatchMapping("/{id}/status")
    public JobApplication updateStatus(@PathVariable Long id, @RequestParam String status) { return service.updateStatus(id, status); }
}
