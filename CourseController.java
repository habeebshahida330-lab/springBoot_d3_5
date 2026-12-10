package com.example.demo.controller;

import com.example.demo.model.Course;
import com.example.demo.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Course> addCourse(@Valid @RequestBody Course course) { return ResponseEntity.status(HttpStatus.CREATED).body(service.addCourse(course)); }
    @GetMapping
    public List<Course> getAllCourses() { return service.getAllCourses(); }
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) { return service.getCourseById(id); }
    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id, @Valid @RequestBody Course course) { return service.updateCourse(id, course); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) { service.deleteCourse(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/trainer/{trainerName}")
    public List<Course> getByTrainer(@PathVariable String trainerName) { return service.getByTrainer(trainerName); }
    @GetMapping("/search/trainer")
    public List<Course> searchByTrainer(@RequestParam String name) { return service.getByTrainer(name); }
    @GetMapping("/mode/{mode}")
    public List<Course> getByMode(@PathVariable String mode) { return service.getByMode(mode); }
    @GetMapping("/fee/below-10000")
    public List<Course> getFeeBelow10000() { return service.getFeeBelow(new BigDecimal("10000")); }
    @GetMapping("/fees-below-10000")
    public List<Course> getFeesBelow10000Alias() { return service.getFeeBelow(new BigDecimal("10000")); }
    @PatchMapping("/{id}/fees-duration")
    public Course updateFeeAndDuration(@PathVariable Long id, @RequestParam BigDecimal fee, @RequestParam Integer duration) { return service.updateFeeAndDuration(id, fee, duration); }
}
