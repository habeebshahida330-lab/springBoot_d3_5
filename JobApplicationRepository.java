package com.example.demo.repository;

import com.example.demo.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByJobRoleContainingIgnoreCase(String jobRole);
    List<JobApplication> findByQualificationContainingIgnoreCase(String qualification);
    List<JobApplication> findByExperienceGreaterThan(Integer experience);
}
