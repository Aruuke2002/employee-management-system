package com.projects.employee_management.repository;

import com.projects.employee_management.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

