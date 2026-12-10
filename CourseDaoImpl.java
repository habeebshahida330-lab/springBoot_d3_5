package com.example.demo.dao;

import com.example.demo.model.Course;
import com.example.demo.repository.CourseRepository;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Component
public class CourseDaoImpl implements CourseDao {
    private final CourseRepository repository;

    public CourseDaoImpl(CourseRepository repository) { this.repository = repository; }

    public Course save(Course course) { return repository.save(course); }
    public List<Course> findAll() { return repository.findAll(); }
    public Optional<Course> findById(Long id) { return repository.findById(id); }
    public void deleteById(Long id) { repository.deleteById(id); }
    public List<Course> findByTrainerName(String trainerName) { return repository.findByTrainerNameContainingIgnoreCase(trainerName); }
    public List<Course> findByCourseMode(String courseMode) { return repository.findByCourseModeIgnoreCase(courseMode); }
    public List<Course> findFeeBelow(BigDecimal fee) { return repository.findByFeeLessThan(fee); }
}
