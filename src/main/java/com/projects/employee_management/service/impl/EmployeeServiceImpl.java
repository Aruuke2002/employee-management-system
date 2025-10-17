package com.projects.employee_management.service.impl;

import com.projects.employee_management.dto.EmployeeDto;
import com.projects.employee_management.entity.Employee;
import com.projects.employee_management.exceptions.ResourceNotFoundException;
import com.projects.employee_management.mapper.EmployeeMapper;
import com.projects.employee_management.publisher.RabbitMQProducer;
import com.projects.employee_management.repository.EmployeeRepository;
import com.projects.employee_management.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private RabbitMQProducer rabbitMQProducer;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {

        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        rabbitMQProducer.sendMessage("Employee CREATED: " + savedEmployee.getFirstName() + " " + savedEmployee.getLastName() + " (ID: " + savedEmployee.getId() + ")");
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployee(Long employeeId) {
        return null;
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = employeeRepository .findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee does not exist with given id : " + employeeId));

        return EmployeeMapper.mapToEmployeeDto(employee);

    }

    @Override
    public List<EmployeeDto> getAllEmployees() {

        List<Employee> employees = employeeRepository.findAll();
        return employees.stream().map((employee) -> EmployeeMapper.mapToEmployeeDto(employee))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteEmployee(Long employeeId) {
        Employee employee = employeeRepository .findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee does not exist with given id : " + employeeId));
        rabbitMQProducer.sendMessage("Employee DELETED: " + employee.getFirstName() + " " + employee.getLastName() + " (ID: " + employeeId + ")");


        employeeRepository.deleteById(employeeId);



    }


}
