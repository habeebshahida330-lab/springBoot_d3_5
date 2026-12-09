
package com.example.demo.Repository;

import com.example.demo.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);

    List<Student> findByDepartmentIgnoreCase(String department);

    List<Student> findByPercentageGreaterThan(Double percentage);
}
