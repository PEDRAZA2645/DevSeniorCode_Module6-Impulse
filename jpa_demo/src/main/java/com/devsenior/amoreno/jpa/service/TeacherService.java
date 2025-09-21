package com.devsenior.amoreno.jpa.service;

import java.util.List;

import com.devsenior.amoreno.jpa.model.dto.TeacherCreateRequest;
import com.devsenior.amoreno.jpa.model.dto.TeacherResponse;
import com.devsenior.amoreno.jpa.model.entity.City;

public interface TeacherService {
    List<TeacherResponse> getAll();
    TeacherResponse create(TeacherCreateRequest teacher);
    List<TeacherResponse> getByCity(String city);
    List<TeacherResponse> getByName(String name1, String name2, String lastName1, String lastName2);
    List<TeacherResponse> getBySalary(Double salary);
}
