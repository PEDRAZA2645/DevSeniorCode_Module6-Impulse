package com.devsenior.amoreno.jpa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.amoreno.jpa.model.dto.CityUpdateRequest;
import com.devsenior.amoreno.jpa.model.entity.City;
import com.devsenior.amoreno.jpa.service.CityService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/api/cities")
@RequiredArgsConstructor
public class CityController {

    private final CityService cityService;
    @GetMapping
    public List<City> getAll() {
        return cityService.getAll();
    }

    @GetMapping("/by_department/{name}")
    public List<City> getDepartment(@PathVariable String name) {
        return cityService.getByDepartment(name);
    }
    

    @PostMapping
    public City create(@RequestBody City city) {
        return cityService.create(city);
    }

    @PutMapping("/{city}")
    public City update(@PathVariable String city, @RequestBody CityUpdateRequest data) {
        return cityService.update(city, data);
    }
    
    


}
