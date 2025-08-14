package com.example.department_service.client;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import com.example.department_service.controller.dto.Employee;

@HttpExchange
public interface EmployeeClient {

	@GetExchange("/employees/departments/{departmentId}")
	public List<Employee> getAllEmployeeByDepartment(@PathVariable Long departmentId);
}
