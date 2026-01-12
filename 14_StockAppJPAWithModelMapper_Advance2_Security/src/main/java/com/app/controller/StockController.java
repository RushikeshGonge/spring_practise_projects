package com.app.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.ErrorDto;
import com.app.dto.StockDto;
import com.app.entity.StockEntity;
import com.app.exception.InvalidStockIdException;
import com.app.service.StockService;

@RestController
@RequestMapping("stockapp")
public class StockController {

	@Autowired
	private StockService service;
	
	@GetMapping("/public/allStocks")
	public List<StockDto> getAllStocks()
	{
		return service.getAllStock();
	}
	
	@PostMapping("/private/addStock")
	public StockDto addNewStock(@RequestBody StockDto stock)
	{
		return service.addNew(stock);
		
	}
	@PostMapping("/private/addAllStock")
	public ResponseEntity<String> addAllStock(@RequestBody List<StockEntity> entityList)
	{
		service.addAllStocks(entityList);
		return new ResponseEntity<String>("All stocks added",HttpStatus.ACCEPTED);
	}
	
	
	@GetMapping("/public/stockById/{id}")
	public StockDto findById(@PathVariable("id") int stockId)
	{
		return service.getStockById(stockId);
	}
	
	@DeleteMapping("/private/removeStock/{id}")
	public String deleteStock(@PathVariable("id") int stockId)
	{
		boolean temp = service.deleteStockById(stockId);
		if(temp == true) return "Stock Deleted";
		else return "Stock does not exist";
	}
	
	@DeleteMapping("/private/removeAllStocks")
	public ResponseEntity<String> deleteAllStocks()
	{
		service.deleteAllStocks();
		return new ResponseEntity<String>("All Stocks deleted",HttpStatus.OK);
	}
	@ExceptionHandler(value = {InvalidStockIdException.class})
	public ResponseEntity<ErrorDto> handleInvalidStockException(Exception e)
	{
		System.out.println("Inside local exception handler...");
		ErrorDto error = new ErrorDto();
		error.setMessage(e.getMessage());
		error.setTime(LocalDateTime.now());
		error.setStatusCode(HttpStatus.NOT_FOUND.value());
		
		return new ResponseEntity<ErrorDto>(error,HttpStatus.BAD_REQUEST);
	}
	
//	@GetMapping("load")
//	public String loadData()
//	{
//		service.load();
//		return "Data loaded successfully...";
//	}
	
	@PutMapping("/private/updateStock")
	public String updateStock(@RequestBody StockDto stock)
	{
		service.updateStock(stock);
		return "Stock updated...";
	}
	
	@GetMapping("/public/find/{market}")
	public ResponseEntity<List<StockDto>> findByMarket(
			@PathVariable("market") String marketName
			){
		List<StockDto> list=service.findByMarket(marketName);
		return new ResponseEntity<List<StockDto>>(list,HttpStatus.OK);
	}
	@GetMapping("/public/find/name/{name}/market/{market}")
	public ResponseEntity<List<StockDto>> findByNameAndMarket(
			@PathVariable("name") String stockName,
			@PathVariable("market") String marketName
			){
		List<StockDto> list=service.findByNameAndMarket(stockName,marketName);
		return new ResponseEntity<List<StockDto>>(list,HttpStatus.OK);
	}
	
	
	@GetMapping("/public/sort/{sortType}")
	public ResponseEntity<List<StockDto>> findNameOrderByPrice(
			@PathVariable("sortType") String sort
			){
		List<StockDto> list=service.findByOrderByPrice(sort);
		return new ResponseEntity<List<StockDto>>(list,HttpStatus.OK);
	}
	
	@GetMapping("/public/searchByName/{name}")
	public ResponseEntity<StockDto> searchByName(@PathVariable("name") String stockName)
	{
		StockDto dto=service.searchStock(stockName);
		if(dto != null) return new ResponseEntity<StockDto>(dto,HttpStatus.OK);
		else return new ResponseEntity<StockDto>(HttpStatus.NOT_FOUND);
	}
	
	@GetMapping("/public/searchByMarket/{market}")
	public ResponseEntity<List<StockDto>> searchByMarket(@PathVariable("market") String marketName)
	{
		List<StockDto> dtoList=service.searchStockByMarket(marketName);
		if(!dtoList.isEmpty())
		{
			return new ResponseEntity<List<StockDto>>(dtoList,HttpStatus.OK);
			
		}
		else return new ResponseEntity<List<StockDto>>(HttpStatus.NOT_FOUND);
	}
	
	@GetMapping("/public/search/page/{startIndex}/records/{recordsPerPage}")
	public ResponseEntity<Page<StockEntity>> findByPage(
			@PathVariable("startIndex") int index,
			@PathVariable("recordsPerPage")int records
			){
		
		Page<StockEntity> page=service.findByPage(index, records);
		return new ResponseEntity<Page<StockEntity>>(page,HttpStatus.OK);
		
	}
	
	@GetMapping("/public/search/filter")
	public List<StockDto> advanceSearch(
			@RequestParam(name="searchText",required=false) String searchText,
			@RequestParam(name="stockName",required=false) String stockName,
			@RequestParam(name="market",required=false) String market,
			@RequestParam(name="sortType",required=false) String sortType,
			@RequestParam(name="startIndex",required=false) int startIndex,
			@RequestParam(name="recordsPerPage",required=false) int recordsPerPage
		
			){
		
		return service.searchStockByMultipleCondition(searchText, market, stockName, sortType, startIndex, recordsPerPage);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
