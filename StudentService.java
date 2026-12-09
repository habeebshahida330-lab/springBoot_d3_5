
package com.example.demo.Service;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Model.Student;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    // Add student
    public Student addStudent(Student student) {

        if (dao.existsByEmail(student.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already registered"
            );
        }

        return dao.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return dao.findAll();
    }

    // Get student by ID
    public Student getStudentById(Long id) {

        return dao.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Student not found with ID: " + id
                )
            );
    }

    // Update student
    public Student updateStudent(Long id, Student newStudent) {

        Student existing = getStudentById(id);

        if (!existing.getEmail().equalsIgnoreCase(newStudent.getEmail())
                && dao.existsByEmail(newStudent.getEmail())) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already registered"
            );
        }

        existing.setStudentName(newStudent.getStudentName());
        existing.setEmail(newStudent.getEmail());
        existing.setDepartment(newStudent.getDepartment());
        existing.setSemester(newStudent.getSemester());
        existing.setPhoneNumber(newStudent.getPhoneNumber());
        existing.setPercentage(newStudent.getPercentage());

        return dao.save(existing);
    }

    // Delete student
    public String deleteStudent(Long id) {

        Student student = getStudentById(id);

        dao.delete(student);

        return "Student deleted successfully";
    }

    // Search by department
    public List<Student> getByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    // Students scoring above 75%
    public List<Student> getAbove75() {
        return dao.findAbovePercentage(75.0);
    }
}
