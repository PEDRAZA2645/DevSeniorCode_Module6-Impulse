package com.devsenior.amoreno.jpa.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.amoreno.jpa.model.dto.TeacherCreateRequest;
import com.devsenior.amoreno.jpa.model.dto.TeacherResponse;
import com.devsenior.amoreno.jpa.model.entity.City;
import com.devsenior.amoreno.jpa.service.TeacherService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

    @GetMapping("")
    public List<TeacherResponse> getAll() {
        return teacherService.getAll();
    }

    @GetMapping("/by_city/{city}")
    public List<TeacherResponse> getAllByCity(@PathVariable String city) {
        return teacherService.getByCity(city);
    }
    
    @GetMapping("/by_name")
    public List<TeacherResponse> getByName(
        @RequestParam(required = false) String name1,
        @RequestParam(required = false) String name2,
        @RequestParam(required = false) String lastName1,
        @RequestParam(required = false) String lastName2
        ) {
        return teacherService.getByName(name1,  name2, lastName1, lastName2);
    }

    @GetMapping("/salary")
    public List<TeacherResponse> getAllBySalary(@RequestParam(defaultValue = "0") Double salary) {
        return teacherService.getBySalary(salary);
    }
    

    @PostMapping
    public TeacherResponse createTeacher(@RequestBody TeacherCreateRequest entity) {
        return teacherService.create(entity);
    }
    
    
}
