package com.devsenior.amoreno.hr.service.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.amoreno.hr.model.entity.Employee;
import com.devsenior.amoreno.hr.repository.EmployeeRepository;
import com.devsenior.amoreno.hr.service.ReportService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final EmployeeRepository employeeRepository;
    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findAllByDepartmentId(Integer.valueOf(department));
    }
    @Override
    public List<Employee> getEmployeesByCountry(String country) {
        // return employeeRepository.findAllByDepartmentLocationCountryId(country);
        return employeeRepository.findAllByCountryId(country);
    }
    
}
