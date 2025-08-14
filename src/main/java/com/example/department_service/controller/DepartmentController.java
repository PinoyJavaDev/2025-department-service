package com.example.department_service.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.department_service.client.EmployeeClient;
import com.example.department_service.controller.dto.Department;
import com.example.department_service.exception.DepartmentNotFoundException;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/departments")
@Slf4j
public class DepartmentController {
	private List<Department> departments = new ArrayList<>();
	
	@Autowired
	private EmployeeClient employeeClient;

	@PostMapping
	public Department createDepartment(@RequestBody Department department) {
		log.info("Creating a new department: {}", department);
		departments.add(department);
		
		return department;
	}
	
	@PutMapping
	public Department updateDepartment(@RequestBody Department department) {
		
		
		Optional<Department> optionalDepartment = departments.stream().filter(dept -> dept.getId().equals(department.getId())).findFirst();
		
		if (optionalDepartment.isPresent()) {
			
			
			Department existingDepartment = optionalDepartment.get();
			log.info("Updating a department from: {} to {}",existingDepartment, department);
			
			existingDepartment.setId(department.getId());
			existingDepartment.setName(department.getName());
		}
		
		return department;
	}
	
	@GetMapping("/{id}")
	public Department getDepartmentById(@PathVariable Long id) {
		log.info("Get department by id: {}",id);
		
		Department dept = departments.stream().filter(department -> department.getId().equals(id)).findFirst().orElseThrow(() -> new DepartmentNotFoundException("Department Not Found."));
		dept.setEmployees(employeeClient.getAllEmployeeByDepartment(id));
		
		return dept;
	}	
	
	@GetMapping
	public List<Department> getAllDepartments() {
		log.info("Get all departments: {}", departments);
		
		departments.forEach(d -> d.setEmployees(employeeClient.getAllEmployeeByDepartment(d.getId())));
		
		return departments;
	}
	

}
