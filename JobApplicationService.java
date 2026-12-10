package com.example.demo.service;

import com.example.demo.model.JobApplication;
import java.util.List;

public interface JobApplicationService {
    JobApplication submitApplication(JobApplication application);
    List<JobApplication> getAllApplications();
    JobApplication getApplicationById(Long id);
    JobApplication updateApplication(Long id, JobApplication application);
    void deleteApplication(Long id);
    List<JobApplication> getByJobRole(String jobRole);
    List<JobApplication> getByQualification(String qualification);
    List<JobApplication> getExperienceAbove(Integer experience);
    JobApplication updateStatus(Long id, String status);
}
