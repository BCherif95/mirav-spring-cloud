package com.miradev.department.service;

import com.miradev.department.dto.DepartmentDto;
import com.miradev.department.entities.Department;
import com.miradev.department.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentDto getDepartmentByCode(String code) {
        Department department = departmentRepository.findByDepCode(code);

        return DepartmentDto.builder()
                .id(department.getId())
                .depName(department.getDepName())
                .depCode(department.getDepCode())
                .build();
    }
}