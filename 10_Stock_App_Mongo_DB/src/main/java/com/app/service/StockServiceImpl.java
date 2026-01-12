package com.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.app.document.StockDocument;
import com.app.dto.StockDto;
import com.app.repo.StockRepository;

@Service
public class StockServiceImpl implements StockService{
	
	
	@Autowired
	private StockRepository stockRepo;
	
	@Override
	public StockDto addNew(StockDto stock) {
		
		StockDocument stockEntity=new StockDocument();
		stockEntity.setStockName(stock.getStockName());
		stockEntity.setPrice(stock.getPrice());
		stockEntity.setMarket(stock.getMarket());
		
		stockEntity=stockRepo.save(stockEntity);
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
	public List<StockDto> getAllStock() {
		// TODO Auto-generated method stub
		List<StockDocument> entityList=stockRepo.findAll();
		
		List<StockDto> dtoList=new ArrayList<>();
		for(StockDocument se:entityList) {
			StockDto dto=new StockDto();
			dto.setStockId(se.getStockId());
			dto.setStockName(se.getStockName());
			dto.setPrice(se.getPrice());
			dto.setMarket(se.getMarket());
			dtoList.add(dto);
		}
		return dtoList;
	}
	@Override
	public StockDto getStockbyId(String id) {
		Optional<StockDocument> op=stockRepo.findById(id);
		if(op.isPresent())
		{
			StockDocument se=op.get();
			StockDto dto=new StockDto();
			dto.setStockId(se.getStockId());
			dto.setStockName(se.getStockName());
			dto.setPrice(se.getPrice());
			dto.setMarket(se.getMarket());
			return dto;
		}
		else
			return null;
	}

	@Override
	public StockDto updateStock(StockDto stock) {
		StockDto dto=getStockbyId(stock.getStockId());
		if(dto!=null) {
			StockDocument se=new StockDocument();
			se.setStockId(stock.getStockId());
			se.setPrice(stock.getPrice());
			se.setMarket(stock.getMarket());
			se.setStockName(stock.getStockName());
			se=stockRepo.save(se);
			
			dto=new StockDto();
			dto.setStockId(se.getStockId());
			dto.setStockName(se.getStockName());
			dto.setPrice(se.getPrice());
			dto.setMarket(se.getMarket());
			return dto;
		}
		else
			return null;
	}

	@Override
	public boolean deleteStockById(String id) {
		// TODO Auto-generated method stub
		if(stockRepo.existsById(id)) {
			stockRepo.deleteById(id);
			return true;
		}
		else
			return false;
	}
	
}
