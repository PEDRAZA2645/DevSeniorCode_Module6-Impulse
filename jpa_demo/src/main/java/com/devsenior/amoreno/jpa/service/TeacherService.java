package com.devsenior.amoreno.jpa.service;

import java.util.List;

import com.devsenior.amoreno.jpa.model.dto.TeacherCreateRequest;
import com.devsenior.amoreno.jpa.model.dto.TeacherResponse;

public interface TeacherService {
    List<TeacherResponse> getAll();
    TeacherResponse create(TeacherCreateRequest teacher);
}
