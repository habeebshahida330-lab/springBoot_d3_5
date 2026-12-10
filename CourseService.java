package com.example.demo.service;

import com.example.demo.model.Course;
import java.math.BigDecimal;
import java.util.List;

public interface CourseService {
    Course addCourse(Course course);
    List<Course> getAllCourses();
    Course getCourseById(Long id);
    Course updateCourse(Long id, Course course);
    void deleteCourse(Long id);
    List<Course> getByTrainer(String trainerName);
    List<Course> getByMode(String mode);
    List<Course> getFeeBelow(BigDecimal fee);
    Course updateFeeAndDuration(Long id, BigDecimal fee, Integer duration);
}
