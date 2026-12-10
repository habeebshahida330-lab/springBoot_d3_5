package com.example.demo.dao;

import com.example.demo.model.Course;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface CourseDao {
    Course save(Course course);
    List<Course> findAll();
    Optional<Course> findById(Long id);
    void deleteById(Long id);
    List<Course> findByTrainerName(String trainerName);
    List<Course> findByCourseMode(String courseMode);
    List<Course> findFeeBelow(BigDecimal fee);
}
