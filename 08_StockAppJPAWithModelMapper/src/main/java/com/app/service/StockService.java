package com.app.service;

import java.util.List;

import com.app.dto.StockDto;

public interface StockService {
	public StockDto addNew(StockDto stock);
	public List<StockDto> getAllStock();
	public StockDto getStockById(int id);
	public StockDto updateStock(StockDto stock);
	public boolean deleteStockById(int id);
	public void load();

}
