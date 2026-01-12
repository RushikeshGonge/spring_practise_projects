package com.app.controller;

import java.util.List;
import com.app.service.StockServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    private final StockServiceImpl stockServiceImpl;

	@Autowired
	private StockService stockService;

    StockController(StockServiceImpl stockServiceImpl) {
        this.stockServiceImpl = stockServiceImpl;
    }

	@GetMapping("/allstocks")
	public List<StockDto> getAllStocks() {
		return stockService.getAllStock();
	}

	@PostMapping()
	public ResponseEntity<StockDto> addNewStock(@RequestBody StockDto stock) {
		
		stock=stockService.addNew(stock);
		
		if(stock!=null)
			return new ResponseEntity<StockDto>(stock,HttpStatus.CREATED);
		else
			return new ResponseEntity<StockDto>(HttpStatus.BAD_REQUEST);
	}
 
	@GetMapping("/stock/{id}")
	public ResponseEntity<StockDto> getStockById(@PathVariable("id") String stockId) {
		
		StockDto stock=stockService.getStockbyId(stockId);
		
	
		if(stock!=null)
			return new ResponseEntity<StockDto>(stock,HttpStatus.OK);
		else
			throw new InvalidStockIdException(stockId+"");	
	}
	
	@PutMapping("/stock")
	public ResponseEntity<StockDto> updateStock(@RequestBody StockDto stock){
		StockDto s=stockService.updateStock(stock);
		if(s!=null)
			return new ResponseEntity<StockDto>(stock,HttpStatus.OK);
		else
			throw new InvalidStockIdException(stock.getStockId()+"");	
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteStock(@PathVariable("id") String stockId){
		boolean flag=stockServiceImpl.deleteStockById(stockId);
		if(flag) {
			return new ResponseEntity<String>("Stock with id "+stockId+" deleted successfully",HttpStatus.OK);
		}
		else {
			return ResponseEntity.status(404).body(" Stock with id : "+stockId+" not found");
		}
			
	}
	
	
}
