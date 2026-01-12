package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.EmployeeDto;
import com.app.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService empService;
	
	@PostMapping("/addEmp")
	public ResponseEntity<String> addMovie(@RequestBody EmployeeDto dto)
	{
		empService.addNewEmp(dto);
		return ResponseEntity.ok("New Emp :" + dto.getEmpName() + " added...");
		
	}
	
	@GetMapping("/getEmpById/{id}")
	public EmployeeDto getEmpById(@PathVariable("id") int empId)
	{
		EmployeeDto dto=empService.getEmpById(empId);
		if(dto != null)
		{
			return dto;
		}
		
		return null;
	}

	
	
}
