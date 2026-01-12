package com.app.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;

import com.app.dto.StockDto;
import com.app.entity.StockEntity;

public interface StockService {
	public StockDto addNew(StockDto stock);
	public List<StockDto> getAllStock();
	public StockDto getStockById(int id);
	public StockDto updateStock(StockDto stock);
	public boolean deleteStockById(int id);
	public boolean deleteAllStocks();
	public void addAllStocks(List<StockEntity> stockList);
	//public void load();
	
	//custom methods
	
	StockDto findByName(String stockName);
	List<StockDto> findByMarket(String market);
	List<StockDto> findByNameAndMarket(String name,String market);
	List<StockDto> findByNameLike(String name);
	
	List<StockDto> findByOrderByPrice(String sortType);
	
	StockDto searchStock(String name);
	
	List<StockDto> searchStockByMarket(String market);
	
	Page<StockEntity> findByPage(int index, int recordsPerPage);
	
	//Advance search
	List<StockDto> searchStockByMultipleCondition(
			String searchText,
			String market,
			String stockName,
			String sortType,
			int index,
			int recordsPerPage
			);

}
