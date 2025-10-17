package com.projects.employee_management.service;

import com.projects.employee_management.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employee);

    EmployeeDto getEmployee(Long employeeId);

    EmployeeDto getEmployeeById(Long employeeId);

    List<EmployeeDto> getAllEmployees();

    void deleteEmployee(Long employeeId);
    // EmployeeDto updateEmployee(EmployeeDto employee);



}
