package com.devsenior.amoreno.hr.service;

import java.util.List;

import com.devsenior.amoreno.hr.model.entity.Employee;

public interface ReportService {

    List<Employee> getAllEmployees();

    List<Employee> getEmployeesByDepartment(String department);

    List<Employee> getEmployeesByCountry(String country);


}
