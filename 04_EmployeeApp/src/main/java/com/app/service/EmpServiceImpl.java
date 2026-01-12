package com.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.app.dto.Employee;

public class EmpServiceImpl implements EmpService{

	private static List<Employee> empList;
	
	static {
		empList = new ArrayList<>();
		
		empList.add(new Employee(1,"Rushi",54000));
		empList.add(new Employee(2,"Rahul",54030));
		empList.add(new Employee(3,"Ved",54045));
		empList.add(new Employee(4,"Nikal",64000));
		empList.add(new Employee(5,"Abhi",56000));
		empList.add(new Employee(6,"Raj",56700));
	}
	@Override
	public String addNewEmp(Employee emp) {
		// TODO Auto-generated method stub
		empList.add(emp);
		return "Employee added successfully...";
	}

	@Override
	public Employee getEmpById(int empId) {
		// TODO Auto-generated method stub
		Optional<Employee> emp = empList.stream().filter(n->n.getEmpId()==empId).findAny();
		if(emp.isPresent()) {
			return emp.get();
		}
		return null;
	}

	@Override
	public List<Employee> getAllEmp() {
		// TODO Auto-generated method stub
		return empList;
	}

	@Override
	public Employee updateEmp(Employee emp) {
		// TODO Auto-generated method stub
		int id = emp.getEmpId();
		Optional<Employee> tempEmp = empList.stream().filter(n->n.getEmpId()==id).findAny();
		if(tempEmp.isPresent())
		{
			tempEmp.get().setName(emp.getName());
			tempEmp.get().setSalary(emp.getSalary());
			
			return tempEmp.get();
		}
		return null;
	}

	@Override
	public boolean deleteEmpById(int empId) {
		// TODO Auto-generated method stub
		Optional<Employee> emp = empList.stream().filter(n->n.getEmpId()==empId).findAny();
		if(emp.isPresent())
		{
			empList.remove(emp.get());
			return true;
		}
		return false;
	}
	
	

}
