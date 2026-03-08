package com.miradev.teacher.service;

import com.miradev.teacher.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(url = "http://localhost:8080", value = "DEPARTMENT")
public interface ApiClient {
    @GetMapping("/api/departments/{code}")
    DepartmentDto getDepByCode(@PathVariable String code);
}
