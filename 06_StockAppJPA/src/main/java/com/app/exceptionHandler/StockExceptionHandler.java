package com.app.exceptionHandler;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.app.dto.ErrorDto;
import com.app.exception.InvalidStockIdException;

@ControllerAdvice //makes class as global exception handler
public class StockExceptionHandler {
	
	@ExceptionHandler(value = {InvalidStockIdException.class})
	public ResponseEntity<ErrorDto> handleInvalidStockException(Exception e)
	{
		ErrorDto error = new ErrorDto();
		error.setMessage(e.getMessage());
		error.setTime(LocalDateTime.now());
		error.setStatusCode(HttpStatus.NOT_FOUND.value());
		
		return new ResponseEntity<ErrorDto>(error,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(value = {NullPointerException.class})
	public ResponseEntity<ErrorDto> handleNullPointerException(Exception e)
	{
		ErrorDto error = new ErrorDto();
		error.setMessage(e.getMessage());
		error.setStatusCode(HttpStatus.BAD_REQUEST.value());
		
		return new ResponseEntity<ErrorDto>(error,HttpStatus.BAD_REQUEST);
	}
	

}
