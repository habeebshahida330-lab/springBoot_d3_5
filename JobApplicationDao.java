package com.example.demo.dao;

import com.example.demo.model.JobApplication;
import java.util.List;
import java.util.Optional;

public interface JobApplicationDao {
    JobApplication save(JobApplication application);
    List<JobApplication> findAll();
    Optional<JobApplication> findById(Long id);
    void deleteById(Long id);
    List<JobApplication> findByJobRole(String jobRole);
    List<JobApplication> findByQualification(String qualification);
    List<JobApplication> findExperienceAbove(Integer experience);
}
