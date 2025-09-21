package com.devsenior.amoreno.jpa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.amoreno.jpa.model.dto.TeacherCreateRequest;
import com.devsenior.amoreno.jpa.model.dto.TeacherResponse;
import com.devsenior.amoreno.jpa.model.entity.City;
import com.devsenior.amoreno.jpa.model.entity.Teacher;
import com.devsenior.amoreno.jpa.repository.CityRepository;
import com.devsenior.amoreno.jpa.repository.TeacherRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final CityRepository cityRepository;

    @Override
    public List<TeacherResponse> getAll() {
        var teachers = teacherRepository.findAll();
        var teacherResponse = teachers.stream()
            .map(this::toResponse)
            .toList();
        return teacherResponse;
    }

    @Override
    public TeacherResponse create(TeacherCreateRequest teacher) {
      
        var entity = teacherRepository.save(toEntity(teacher));

        return toResponse(entity);
    }

    private Teacher toEntity(TeacherCreateRequest teacher){
        var city = cityRepository.findById(teacher.getCity());
        return new Teacher(
            teacher.getDocument(), 
            teacher.getFirstName(), 
            teacher.getSecondName(), 
            teacher.getFirstLastName(), 
            teacher.getSecondLastName(), 
            teacher.getEmail(), 
            teacher.getPrefix(), 
            teacher.getPhoneNumber(), 
            teacher.getAddress(), 
            teacher.getAdditionalAddress(), 
            teacher.getSalary(), 
            city.orElseGet(() -> {
                var entity = new City(teacher.getCity());
                entity = cityRepository.save(entity);
                return entity;
            }));
    }

private TeacherResponse toResponse(Teacher entity) {
    TeacherResponse response = new TeacherResponse();
    response.setDocument(entity.getDocument());
    response.setFirstName(entity.getFirstName() 
        + (entity.getSecondName() == null ? "": ", "  + entity.getSecondName()));
    response.setFirstLastName(entity.getFirstLastName() 
        + (entity.getSecondLastName() == null ? "": ", "  + entity.getSecondLastName()));
    response.setEmail(entity.getEmail());
    response.setPhoneNumber (entity.getPrefix() == null ? "":  entity.getPrefix() 
        + " " + entity.getPhoneNumber());
    response.setAddress(entity.getAddress() 
    + (entity.getAdditionalAddress() == null ? "": ", " + entity.getAdditionalAddress()));
    response.setSalary(entity.getSalary());
    response.setCity(entity.getCity().getName());
    response.setDepartment(entity.getCity().getDepartment());
    return response;
}

}
