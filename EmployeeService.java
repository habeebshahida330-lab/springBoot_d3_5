
package com.example.demo.Service;

import com.example.demo.DAO.EmployeeDAO;
import com.example.demo.Model.Employee;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    // Add employee
    public Employee addEmployee(Employee employee) {

        if (dao.existsByEmail(employee.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already registered"
            );
        }

        return dao.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return dao.findAll();
    }

    // Get employee by ID
    public Employee getEmployeeById(Long id) {

        return dao.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Employee not found with ID: " + id
                )
            );
    }

    // Update employee details
    public Employee updateEmployee(Long id, Employee newEmployee) {

        Employee existing = getEmployeeById(id);

        if (!existing.getEmail().equalsIgnoreCase(newEmployee.getEmail())
                && dao.existsByEmail(newEmployee.getEmail())) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already registered"
            );
        }

        existing.setEmployeeName(newEmployee.getEmployeeName());
        existing.setEmail(newEmployee.getEmail());
        existing.setDepartment(newEmployee.getDepartment());
        existing.setDesignation(newEmployee.getDesignation());
        existing.setSalary(newEmployee.getSalary());
        existing.setJoiningDate(newEmployee.getJoiningDate());

        return dao.save(existing);
    }

    // Delete employee
    public String deleteEmployee(Long id) {

        Employee employee = getEmployeeById(id);

        dao.delete(employee);

        return "Employee deleted successfully";
    }

    // Search by department
    public List<Employee> getByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    // Salary above 50000
    public List<Employee> getAboveSalary() {
        return dao.findAboveSalary(50000.0);
    }

    // Update only salary
    public Employee updateSalary(Long id, Double salary) {

        Employee employee = getEmployeeById(id);

        employee.setSalary(salary);

        return dao.save(employee);
    }
}
