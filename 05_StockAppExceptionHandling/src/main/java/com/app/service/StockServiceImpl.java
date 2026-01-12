package com.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.app.dto.StockDto;
import com.app.exception.InvalidStockIdException;

@Service
public class StockServiceImpl implements StockService {
	
	private static List<StockDto> data;
	
	static {
		
		data = new ArrayList<>();
		
		data.add(new StockDto(1,"SBI",500,"BSE"));
		data.add(new StockDto(2,"MRF",150000,"NSE"));
		data.add(new StockDto(3,"ICICI",5050,"BSE"));
		data.add(new StockDto(4,"ZENSAR",800,"NSE"));
		data.add(new StockDto(5,"RELIANCE",2500,"BSE"));
		data.add(new StockDto(6,"INFOSYS",3500,"BSE"));
		data.add(new StockDto(7,"TCS",5400,"NSE"));
		data.add(new StockDto(8,"BHEL",5600,"BSE"));
		data.add(new StockDto(9,"BP",2200,"NSE"));
		
		
	}
	
	
	
	@Override
	public StockDto addNew(StockDto stock) {
		// TODO Auto-generated method stub
		data.add(stock);
		return stock;
	}
	@Override
	public boolean deleteStockById(int id) {
		// TODO Auto-generated method stub
		Optional<StockDto> stock = data.stream().filter(n->n.getStockId()==id).findAny();
		if(stock.isPresent()) 
			{
				data.remove(stock.get());
				return true;
				
			}
		return false;
	}
	@Override
	public List<StockDto> getAllStock() {
		// TODO Auto-generated method stub
		return data;
	}
	@Override
	public StockDto getStockById(int id) {
		// TODO Auto-generated method stub
		Optional<StockDto> stock = data.stream().filter(n->n.getStockId()==id).findAny();		
		
		if(stock.isPresent()) return stock.get();
		else throw new InvalidStockIdException("Invalid Stock Id...");
		
	}
//	@Override
//	public StockDto updateStock(StockDto stock) {
//		// TODO Auto-generated method stub
//		
//	}
	
	

}
