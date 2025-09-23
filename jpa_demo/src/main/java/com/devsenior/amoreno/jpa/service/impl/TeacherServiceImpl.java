package com.devsenior.amoreno.jpa.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.devsenior.amoreno.jpa.model.dto.TeacherCreateRequest;
import com.devsenior.amoreno.jpa.model.dto.TeacherResponse;
import com.devsenior.amoreno.jpa.model.entity.City;
import com.devsenior.amoreno.jpa.model.entity.Teacher;
import com.devsenior.amoreno.jpa.repository.CityRepository;
import com.devsenior.amoreno.jpa.repository.CustomRepository;
import com.devsenior.amoreno.jpa.repository.TeacherRepository;
import com.devsenior.amoreno.jpa.service.TeacherService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;

@Service
// @RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final CityRepository cityRepository;
    private final CustomRepository customRepository;

    

    public TeacherServiceImpl(TeacherRepository teacherRepository, CityRepository cityRepository,
            CustomRepository customRepository) {
        this.teacherRepository = teacherRepository;
        this.cityRepository = cityRepository;
        this.customRepository = customRepository;
    }

    @Override
    public List<TeacherResponse> getAll() {
        var teachers = teacherRepository.findAll();
        var teacherResponse = teachers.stream()
                .map(this::toResponse)
                .toList();
        return teacherResponse;
    }

    @Override
    public List<TeacherResponse> getByCity(String city) {
        return teacherRepository.findAllByCityNameContaining(city).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<TeacherResponse> getByName(String name1, String name2, String lastName1, String lastName2) {
        // if(name1 != null && name2 != null && lastName1 != null && lastName2 != null)
        //     return teacherRepository.findByFirstNameAndSecondNameAndFirstLastNameAndSecondLastName(
        //     name1, name2, lastName1, lastName2).stream()
        //     .map(this::toResponse)
        //     .toList();
        // return teacherRepository.findAllByFirstNameOrSecondNameOrFirstLastNameOrSecondLastName(
        //     name1, name2, lastName1, lastName2).stream()
        //     .map(this::toResponse)
        //     .toList();

        // return customRepository.findTeachersByName(
        //     name1, name2, lastName1, lastName2).stream()
        //     .map(this::toResponse)
        //     .toList();

        //finByExample
        var query = new Teacher();
        query.setFirstName(name1 != null ? name1 : null);
        query.setSecondName(name2 != null ? name2 : null);
        query.setFirstLastName(lastName1 != null ? lastName1 : null);
        query.setSecondLastName(lastName2 != null ? lastName2 : null);
        return teacherRepository.findAll(Example.of(query)).stream()
        .map(this::toResponse)
        .toList();
    }

    @Override
    public List<TeacherResponse> getBySalary(Double salary) {
        return teacherRepository.lookingBySalary(salary).stream()
        .map(this::toResponse)
        .toList();
    }

    @Override
    public TeacherResponse create(TeacherCreateRequest teacher) {

        var entity = teacherRepository.save(toEntity(teacher));

        return toResponse(entity);
    }

    private Teacher toEntity(TeacherCreateRequest teacher) {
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
                + (entity.getSecondName() == null ? "" : ", " + entity.getSecondName()));
        response.setFirstLastName(entity.getFirstLastName()
                + (entity.getSecondLastName() == null ? "" : ", " + entity.getSecondLastName()));
        response.setEmail(entity.getEmail());
        response.setPhoneNumber(entity.getPrefix() == null ? ""
                : entity.getPrefix()
                        + " " + entity.getPhoneNumber());
        response.setAddress(entity.getAddress()
                + (entity.getAdditionalAddress() == null ? "" : ", " + entity.getAdditionalAddress()));
        response.setSalary(entity.getSalary());
        response.setCity(entity.getCity().getName());
        response.setDepartment(entity.getCity().getDepartment());
        return response;
    }
}
