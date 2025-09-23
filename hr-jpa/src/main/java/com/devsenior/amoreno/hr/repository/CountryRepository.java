package com.devsenior.amoreno.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.amoreno.hr.model.entity.Country;

public interface CountryRepository extends JpaRepository<Country, String>{

}
