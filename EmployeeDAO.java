
package com.example.demo.DAO;

import com.example.demo.Model.Employee;
import com.example.demo.Repository.EmployeeRepository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDAO {

    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }

    public Optional<Employee> findById(Long id) {
        return repository.findById(id);
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    public List<Employee> findByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<Employee> findAboveSalary(Double salary) {
        return repository.findBySalaryGreaterThan(salary);
    }

    public void delete(Employee employee) {
        repository.delete(employee);
    }
}
