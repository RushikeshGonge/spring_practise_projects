package com.app.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dto.EmployeeDto;
import com.app.entity.EmployeeEntity;
import com.app.repo.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository empRepo;
	
	@Autowired
	ModelMapper modelMapper;
	
	
	public EmployeeDto addNewEmp(EmployeeDto dto)
	{
		EmployeeEntity e = modelMapper.map(dto,EmployeeEntity.class);
		empRepo.save(e);
		return dto;
	}
	
	public EmployeeDto getEmpById(int empId)
	{
		Optional<EmployeeEntity> e=empRepo.findById(empId);
		if(e.isPresent())
		{
			EmployeeDto emp=modelMapper.map(e, EmployeeDto.class);
			return emp;
		}
		return null;
	}

}
