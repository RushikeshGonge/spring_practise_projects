package com.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.app.dto.StockDto;
import com.app.entity.StockEntity;
import com.app.exception.InvalidStockIdException;
import com.app.repository.StockRepo;

@Service
public class StockServiceImpl implements StockService {
	
	@Autowired
	private StockRepo repo;	
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public StockDto addNew(StockDto stock) {
		StockEntity e = convertDtoToEntity(stock);
		repo.save(e);
		return convertEntityToDto(e);
		
	}
	@Override
	public boolean deleteStockById(int id) {
		if(repo.existsById(id)) {
			repo.deleteById(id);
			return true;
		}
		return false;
			
		}
	@Override
	public List<StockDto> getAllStock() {
		List<StockEntity> entityList=repo.findAll();
		
		List<StockDto> dtoList = new ArrayList<>();
		
		for(StockEntity e : entityList)
		{
			StockDto dto = convertEntityToDto(e);
			dtoList.add(dto);
		}
		return dtoList;
		
	}
	@Override
	public StockDto getStockById(int id) {
		Optional<StockEntity> op=repo.findById(id);
		StockEntity e = new StockEntity();
		e = op.get();
		if(op.isPresent()) {
			StockDto dto = convertEntityToDto(e);
			
			return dto;
			
		}
		return null;
		
	}
	@Override
	public void load() {
		// TODO Auto-generated method stub
		List<StockDto> data;
		data = new ArrayList<>();
		data.add(new StockDto("SBI",500,"BSE"));
		data.add(new StockDto("MRF",150000,"NSE"));
		data.add(new StockDto("ICICI",5050,"BSE"));
		data.add(new StockDto("ZENSAR",800,"NSE"));
		data.add(new StockDto("RELIANCE",2500,"BSE"));
		data.add(new StockDto("INFOSYS",3500,"BSE"));
		data.add(new StockDto("TCS",5400,"NSE"));
		data.add(new StockDto("BHEL",5600,"BSE"));
		data.add(new StockDto("BP",2200,"NSE"));
		
		List<StockEntity> entityList = new ArrayList<>();
		for(StockDto s : data)
		{
			StockEntity e = convertDtoToEntity(s);			
			entityList.add(e);
		}
		
		repo.saveAll(entityList);
		
	}
	@Override
	public StockDto updateStock(StockDto stock) {
		// TODO Auto-generated method stub
		StockDto dto = getStockById(stock.getStockId());
		if(dto!= null)
		{
			StockEntity entity = convertDtoToEntity(dto);
			entity = repo.save(entity);
			return convertEntityToDto(entity);
		}
		return null;
	}
	
	private StockEntity convertDtoToEntity(StockDto dto) {
		// 1. step : create type map object
		//TypeMap<StockDto, StockEntity> typeMap=modelMapper.typeMap(StockDto.class, StockEntity.class);
		
		return modelMapper.map(dto	, StockEntity.class);
	}
	
	private StockDto convertEntityToDto(StockEntity entity) {
		return modelMapper.map(entity, StockDto.class);
	}

	

}
