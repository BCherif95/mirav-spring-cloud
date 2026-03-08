package com.miradev.department.repository;

import com.miradev.department.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    Department findByDepCode(String depCode);
}
