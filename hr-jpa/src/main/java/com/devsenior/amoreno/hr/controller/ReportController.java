package com.devsenior.amoreno.hr.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.amoreno.hr.model.entity.Employee;
import com.devsenior.amoreno.hr.service.ReportService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/hr/reports")
@RequiredArgsConstructor
public class ReportController {
    private final ReportService reportService;

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return reportService.getAllEmployees();
    }
    
    @GetMapping("/employees/department")
    public List<Employee> getAllEmployeesDepartment(@RequestParam String id) {
        return reportService.getEmployeesByDepartment(id);
    }

    @GetMapping("/employees/country")
    public List<Employee> getAllEmployeesCountry(@RequestParam String id) {
        return reportService.getEmployeesByCountry(id);
    }
    
}
