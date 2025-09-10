package com.myapps.mgntapp.repository;

import com.myapps.mgntapp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByRollNo(String rollNo);
    Student findByRollNo(String rollNo);
}
