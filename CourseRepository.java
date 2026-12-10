package com.example.demo.repository;

import com.example.demo.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTrainerNameContainingIgnoreCase(String trainerName);
    List<Course> findByCourseModeIgnoreCase(String courseMode);
    List<Course> findByFeeLessThan(BigDecimal fee);
}
