package com.app.controller;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
	
	@GetMapping("/hello")
	public String hello()
	{
		return "Hello, welocme to spring security...";
		
	}
	
	@GetMapping("/time")
	public LocalDateTime getTime()
	{
		return LocalDateTime.now();
	}

}
