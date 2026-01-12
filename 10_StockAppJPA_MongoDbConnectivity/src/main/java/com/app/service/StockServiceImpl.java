package com.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.StockEntity;
import com.app.document.StockDocument;
import com.app.dto.StockDto;
import com.app.exception.InvalidStockIdException;
import com.app.repository.StockRepo;

@Service
public class StockServiceImpl implements StockService {
	
	@Autowired
	private StockRepo repo;	
	
	@Override
	public StockDto addNew(StockDto stock) {
		StockDocument stockEntity=new StockDocument();
		stockEntity.setStockName(stock.getStockName());
		stockEntity.setPrice(stock.getPrice());
		stockEntity.setMarket(stock.getMarket());
		
		stockEntity=repo.save(stockEntity);
		if(stockEntity!=null) {
			StockDto dto=new StockDto();
			dto.setStockId(stockEntity.getStockId());
			dto.setStockName(stockEntity.getStockName());
			dto.setPrice(stockEntity.getPrice());
			dto.setMarket(stockEntity.getMarket());
			return dto;
		}
		else
			return null;
		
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
			StockDto dto = new StockDto();
			dto.setStockId(e.getStockId());
			dto.setStockName(e.getStockName());
			dto.setPrice(e.getPrice());
			dto.setMarket(e.getMarket());
			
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
			StockDto dto = new StockDto();
			dto.setStockId(e.getStockId());
			dto.setStockName(e.getStockName());
			dto.setPrice(e.getPrice());
			dto.setMarket(e.getMarket());
			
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
			StockEntity e = new StockEntity();
			e.setStockId(s.getStockId());
			e.setStockName(s.getStockName());
			e.setPrice(s.getPrice());
			e.setMarket(s.getMarket());
			
			entityList.add(e);
		}
		
		repo.saveAll(entityList);
		
	}
	@Override
	public StockDto updateStock(StockDto stock) {
		// TODO Auto-generated method stub
		StockEntity e = new StockEntity();
		e.setStockId(stock.getStockId());
		e.setStockName(stock.getStockName());
		e.setPrice(stock.getPrice());
		e.setMarket(stock.getMarket());
		repo.save(e);
		
		return stock;
		
	}

	

}
