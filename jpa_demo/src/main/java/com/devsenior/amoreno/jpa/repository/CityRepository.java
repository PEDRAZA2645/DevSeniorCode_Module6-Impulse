package com.devsenior.amoreno.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devsenior.amoreno.jpa.model.entity.City;
import java.util.List;


@Repository
public interface CityRepository extends JpaRepository<City, String> {
    List<City> findByDepartmentContainingIgnoreCase(String department);
}
