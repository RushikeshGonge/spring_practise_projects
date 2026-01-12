package com.app.service;

import java.util.List;

import com.app.dto.Employee;

public interface EmpService {
	
	public String addNewEmp(Employee emp);	
	public Employee getEmpById(int empId);
	public List<Employee> getAllEmp();
	public Employee updateEmp(Employee emp);
	public boolean deleteEmpById(int empId);
	
	

}
