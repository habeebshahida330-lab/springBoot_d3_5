package com.example.demo.dao;

import com.example.demo.model.JobApplication;
import com.example.demo.repository.JobApplicationRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class JobApplicationDaoImpl implements JobApplicationDao {
    private final JobApplicationRepository repository;
    public JobApplicationDaoImpl(JobApplicationRepository repository) { this.repository = repository; }

    public JobApplication save(JobApplication application) { return repository.save(application); }
    public List<JobApplication> findAll() { return repository.findAll(); }
    public Optional<JobApplication> findById(Long id) { return repository.findById(id); }
    public void deleteById(Long id) { repository.deleteById(id); }
    public List<JobApplication> findByJobRole(String jobRole) { return repository.findByJobRoleContainingIgnoreCase(jobRole); }
    public List<JobApplication> findByQualification(String qualification) { return repository.findByQualificationContainingIgnoreCase(qualification); }
    public List<JobApplication> findExperienceAbove(Integer experience) { return repository.findByExperienceGreaterThan(experience); }
}
