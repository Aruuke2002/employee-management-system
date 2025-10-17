package com.projects.employee_management;

import jdk.jfr.Enabled;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories
@SpringBootApplication
public class EmployeeManagementApplication {

	public static void main(String[] args) {

        SpringApplication.run(EmployeeManagementApplication.class, args);
	}

}
