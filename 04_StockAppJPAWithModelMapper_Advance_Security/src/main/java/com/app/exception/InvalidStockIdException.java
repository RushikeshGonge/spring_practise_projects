package com.app.exception;

public class InvalidStockIdException extends RuntimeException{
	private String message;
	public InvalidStockIdException() {
		// TODO Auto-generated constructor stub
	}
	public InvalidStockIdException(String message) {
		super(message);
		
	}
	@Override
	public String toString() {
		return "InvalidStockIdException [message=" + message + "]";
	}
		
	
	

}
