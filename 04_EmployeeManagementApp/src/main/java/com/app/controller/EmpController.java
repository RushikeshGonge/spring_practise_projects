package com.app.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.app.dto.Employee;
import com.app.service.EmpService;

public class EmpController {
	@Autowired
	private EmpService service;
	
	@GetMapping("/allEmp")
	public ResponseEntity<List<Employee>> getAllEmp()
	{
		return new ResponseEntity<List<Employee>>(service.getAllEmp(),HttpStatus.OK);
	}
	
	@GetMapping("/emp/{id}")
	public ResponseEntity<Employee> getEmpById(@PathVariable("id") int empId)
	{
		Employee emp = service.getEmpById(empId);
		
		if(emp != null)
		{
			return new ResponseEntity<Employee>(emp,HttpStatus.OK);
		}
		return new ResponseEntity<Employee>(HttpStatus.NOT_FOUND);	
	}
	
	@PostMapping()
	public String addNewEmp(@RequestBody Employee emp)
	{
		service.addNewEmp(emp);
		return "Employee added successfully...";
	}
	
	@PutMapping("updateEmp")
	public String updateEmp(@RequestBody Employee emp)
	{
		
		Employee temp=service.updateEmp(emp);
		if(temp != null)
		{
			return "Employee updated successfully...";
		}
		return "Employee not found...";
	}
	
	@DeleteMapping("emp/{id}")
	public String deleteEmpById(@PathVariable("id") int empId)
	{
		boolean flag=service.deleteEmpById(empId);
		if(flag)
		{
			return "Employee with id "+empId+" deleted successfully...";
			
		}
		return "Employee does not exist...";
	}
	

}
