package com.app.controller;

import java.util.List;
import com.app.service.StockServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.StockDto;
import com.app.exception.InvalidStockIdException;
import com.app.service.StockService;

@RestController
@RequestMapping("/stockapp")
public class StockController {

    private  StockServiceImpl stockServiceImpl;

	@Autowired
	private StockService stockService;

    StockController(StockServiceImpl stockServiceImpl) {
        this.stockServiceImpl = stockServiceImpl;
    }

	@GetMapping("/allstocks")
	public List<StockDto> getAllStocks() {
		return stockService.getAllStock();
	}

	
	@PostMapping(value="/addnew",consumes = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE},produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
	public ResponseEntity<StockDto> addNewStock(@RequestBody StockDto newStock) {
	System.out.println("In add new ");
		String username=  SecurityContextHolder.getContext().getAuthentication().getName();
		//Here we are accessing the user name who has logged in and who has token to add new stock.
		System.out.println(username);
		StockDto StockDTO= stockService.addNew(newStock);
		return new ResponseEntity<StockDto>(StockDTO,HttpStatus.OK);
	}
 
	@GetMapping("/stock/{id}")
	public ResponseEntity<StockDto> getStockById(@PathVariable("id") int stockId) {
		
		StockDto stock=stockService.getStockbyId(stockId);
		
	
		if(stock!=null)
			return new ResponseEntity<StockDto>(stock,HttpStatus.OK);
		else
			throw new InvalidStockIdException(stockId+"");	
	}
	
	@PutMapping("/update")
	public ResponseEntity<StockDto> updateStock(@RequestBody StockDto stock){
		StockDto s=stockService.updateStock(stock);
		if(s!=null)
			return new ResponseEntity<StockDto>(stock,HttpStatus.OK);
		else
			throw new InvalidStockIdException(stock.getStockId()+"");	
	}
	@DeleteMapping("/remove/{id}")
	public ResponseEntity<String> deleteStock(@PathVariable("id") int stockId){
		boolean flag=stockServiceImpl.deleteStockById(stockId);
		if(flag) {
			return new ResponseEntity<String>("Stock with id "+stockId+" deleted successfully",HttpStatus.OK);
		}
		else {
			return ResponseEntity.status(404).body(" Stock with id : "+stockId+" not found");
		}
			
	}
	
	
}
