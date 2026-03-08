package com.miradev.teacher.service;

import com.miradev.teacher.dto.APIResponseDto;
import com.miradev.teacher.dto.DepartmentDto;
import com.miradev.teacher.dto.TeacherDto;
import com.miradev.teacher.entities.Teacher;
import com.miradev.teacher.repository.TeacherRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final ApiClient apiClient;
    private final WebClient webClient;

    public TeacherDto save(TeacherDto teacherDto) {
        Teacher teacher = Teacher.builder()
                .firstName(teacherDto.getFirstName())
                .lastName(teacherDto.getLastName())
                .depCode(teacherDto.getDepCode())
                .build();

        Teacher saved = teacherRepository.save(teacher);

        return TeacherDto.builder()
                .id(saved.getId())
                .firstName(saved.getFirstName())
                .lastName(saved.getLastName())
                .depCode(saved.getDepCode())
                .build();
    }

    public List<TeacherDto> findAll() {
        return teacherRepository.findAll()
                .stream()
                .map(teacher -> TeacherDto.builder()
                        .id(teacher.getId())
                        .firstName(teacher.getFirstName())
                        .lastName(teacher.getLastName())
                        .depCode(teacher.getDepCode())
                        .build())
                .toList();
    }

    public APIResponseDto getTeacherById(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Teacher not found with id: " + id));

        DepartmentDto departmentDto = apiClient.getDepByCode(teacher.getDepCode());
        TeacherDto teacherDto = TeacherDto.builder()
                .id(teacher.getId())
                .firstName(teacher.getFirstName())
                .lastName(teacher.getLastName())
                .depCode(teacher.getDepCode())
                .depName(departmentDto.getDepName())
                .build();

        return APIResponseDto.builder()
                .teacherDto(teacherDto)
                .departmentDto(departmentDto)
                .build();
    }
}