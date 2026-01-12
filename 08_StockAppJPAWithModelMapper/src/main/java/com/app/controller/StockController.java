package com.app.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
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
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.ErrorDto;
import com.app.dto.StockDto;
import com.app.exception.InvalidStockIdException;
import com.app.service.StockService;

@RestController
public class StockController {

	@Autowired
	private StockService service;
	
	@GetMapping("/allStocks")
	public List<StockDto> getAllStocks()
	{
		return service.getAllStock();
	}
	
	@PostMapping()
	public StockDto addNewStock(@RequestBody StockDto stock)
	{
		return service.addNew(stock);
		
	}
	
	@GetMapping("/stockById/{id}")
	public StockDto findById(@PathVariable("id") int stockId)
	{
		return service.getStockById(stockId);
	}
	
	@DeleteMapping("/stock/{id}")
	public String deleteStock(@PathVariable("id") int stockId)
	{
		boolean temp = service.deleteStockById(stockId);
		if(temp == true) return "Stock Deleted";
		else return "Stock does not exist";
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
	
	@GetMapping("load")
	public String loadData()
	{
		service.load();
		return "Data loaded successfully...";
	}
	
	@PutMapping("updateStock")
	public String updateStock(@RequestBody StockDto stock)
	{
		service.updateStock(stock);
		return "Stock updated...";
	}
	
	
}
