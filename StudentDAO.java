
package com.example.demo.DAO;

import com.example.demo.Model.Student;
import com.example.demo.Repository.StudentRepository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    public Student save(Student student) {
        return repository.save(student);
    }

    public List<Student> findAll() {
        return repository.findAll();
    }

    public Optional<Student> findById(Long id) {
        return repository.findById(id);
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    public List<Student> findByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<Student> findAbovePercentage(Double percentage) {
        return repository.findByPercentageGreaterThan(percentage);
    }

    public void delete(Student student) {
        repository.delete(student);
    }
}
