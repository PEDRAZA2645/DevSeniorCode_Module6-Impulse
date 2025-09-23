package com.devsenior.amoreno.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devsenior.amoreno.hr.model.entity.Job;

@Repository
public interface JobRepository extends JpaRepository<Job, Integer>{

}
