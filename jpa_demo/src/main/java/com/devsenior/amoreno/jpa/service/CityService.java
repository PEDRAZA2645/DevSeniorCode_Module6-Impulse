package com.devsenior.amoreno.jpa.service;

import java.util.List;

import com.devsenior.amoreno.jpa.model.dto.CityUpdateRequest;
import com.devsenior.amoreno.jpa.model.entity.City;

public interface CityService {

    List<City> getAll();
    City create(City city);
    City update(String city, CityUpdateRequest data);
    List<City> getByDepartment(String name);

}
