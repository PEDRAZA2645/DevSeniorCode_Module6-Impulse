package com.devsenior.amoreno.jpa.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.amoreno.jpa.model.dto.TeacherCreateRequest;
import com.devsenior.amoreno.jpa.model.dto.TeacherResponse;
import com.devsenior.amoreno.jpa.service.TeacherService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

    @GetMapping("")
    public List<TeacherResponse> getAll() {
        return teacherService.getAll();
    }

    @PostMapping
    public TeacherResponse createTeacher(@RequestBody TeacherCreateRequest entity) {
        return teacherService.create(entity);
    }
    
    
}
