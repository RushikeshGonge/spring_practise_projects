package com.app.exception;

import java.time.LocalDateTime;

public class ErrorDto {
	private int statusCode;
	private String message;
	private LocalDateTime time;
	public ErrorDto() {
		// TODO Auto-generated constructor stub
	}
	public ErrorDto(int statusCoded, String message, LocalDateTime time) {
		super();
		this.statusCode = statusCoded;
		this.message = message;
		this.time = time;
	}
	public int getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public LocalDateTime getTime() {
		return time;
	}
	public void setTime(LocalDateTime time) {
		this.time = time;
	}
	@Override
	public String toString() {
		return "ErrorDto [statusCode=" + statusCode + ", message=" + message + ", time=" + time + "]";
	}
	
	
}
