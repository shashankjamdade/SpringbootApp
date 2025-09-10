package com.myapps.mgntapp.repository;

import com.myapps.mgntapp.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    Department findByDeptName(String deptName);
}

