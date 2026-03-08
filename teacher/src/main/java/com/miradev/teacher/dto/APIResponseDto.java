package com.miradev.teacher.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class APIResponseDto {
    private TeacherDto teacherDto;
    private DepartmentDto departmentDto;
}
