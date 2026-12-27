
package com.training.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.training.studentmanagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
