package com.devsenior.amoreno.jpa.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.amoreno.jpa.model.dto.CityUpdateRequest;
import com.devsenior.amoreno.jpa.model.entity.City;
import com.devsenior.amoreno.jpa.repository.CityRepository;
import com.devsenior.amoreno.jpa.service.CityService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;

    @Override
    public List<City> getAll() {
        var city = cityRepository.findAll();
        return city;
    }

    @Override
    public List<City> getByDepartment(String name) {
       return cityRepository.findByDepartmentContainingIgnoreCase(name);
    }

    @Override
    public City create(City city) {
        return cityRepository.save(city);
    }

    @Override
    public City update(String city, CityUpdateRequest data) {
        return cityRepository.save(new City(city, data.getDepartment()));
    }

    
}
