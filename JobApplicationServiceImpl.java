package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.JobApplication;
import com.example.demo.repository.JobApplicationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {
    private final JobApplicationRepository repository;
    public JobApplicationServiceImpl(JobApplicationRepository repository) { this.repository = repository; }
    public JobApplication submitApplication(JobApplication application) { application.setApplicationId(null); return repository.save(application); }
    public List<JobApplication> getAllApplications() { return repository.findAll(); }
    public JobApplication getApplicationById(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Job application not found with id: " + id)); }
    public JobApplication updateApplication(Long id, JobApplication application) {
        JobApplication existing = getApplicationById(id);
        existing.setCandidateName(application.getCandidateName()); existing.setEmail(application.getEmail()); existing.setPhoneNumber(application.getPhoneNumber());
        existing.setJobRole(application.getJobRole()); existing.setQualification(application.getQualification()); existing.setExperience(application.getExperience()); existing.setApplicationStatus(application.getApplicationStatus());
        return repository.save(existing);
    }
    public void deleteApplication(Long id) { getApplicationById(id); repository.deleteById(id); }
    public List<JobApplication> getByJobRole(String jobRole) { return repository.findByJobRoleContainingIgnoreCase(jobRole); }
    public List<JobApplication> getByQualification(String qualification) { return repository.findByQualificationContainingIgnoreCase(qualification); }
    public List<JobApplication> getExperienceAbove(Integer experience) { return repository.findByExperienceGreaterThan(experience); }
    public JobApplication updateStatus(Long id, String status) { JobApplication existing = getApplicationById(id); existing.setApplicationStatus(status); return repository.save(existing); }
}
