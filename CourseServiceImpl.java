package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Course;
import com.example.demo.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository repository;
    public CourseServiceImpl(CourseRepository repository) { this.repository = repository; }

    public Course addCourse(Course course) { course.setCourseId(null); return repository.save(course); }
    public List<Course> getAllCourses() { return repository.findAll(); }
    public Course getCourseById(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id)); }
    public Course updateCourse(Long id, Course course) {
        Course existing = getCourseById(id);
        existing.setCourseName(course.getCourseName()); existing.setCourseDescription(course.getCourseDescription());
        existing.setDuration(course.getDuration()); existing.setFee(course.getFee());
        existing.setTrainerName(course.getTrainerName()); existing.setCourseMode(course.getCourseMode());
        return repository.save(existing);
    }
    public void deleteCourse(Long id) { getCourseById(id); repository.deleteById(id); }
    public List<Course> getByTrainer(String trainerName) { return repository.findByTrainerNameContainingIgnoreCase(trainerName); }
    public List<Course> getByMode(String mode) { return repository.findByCourseModeIgnoreCase(mode); }
    public List<Course> getFeeBelow(BigDecimal fee) { return repository.findByFeeLessThan(fee); }
    public Course updateFeeAndDuration(Long id, BigDecimal fee, Integer duration) {
        Course existing = getCourseById(id); existing.setFee(fee); existing.setDuration(duration); return repository.save(existing);
    }
}
