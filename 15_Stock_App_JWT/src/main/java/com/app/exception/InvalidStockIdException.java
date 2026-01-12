package com.app.exception;

public class InvalidStockIdException extends RuntimeException {
	private String message;
	public InvalidStockIdException(String message) {
		super(message);
	}
	@Override
	public String toString() {
		return "InvalidStockIdException [message=" + message + "]";
	}
	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return "Stock with "+super.getMessage()+" is nor present";
	}
}
