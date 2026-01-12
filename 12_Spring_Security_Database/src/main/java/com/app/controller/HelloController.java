package com.app.controller;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class HelloController {
	@GetMapping("/hello")
	public String hello() {
		return "Hello...Welcome to Spring Security..";
	}
	
	@GetMapping("/time")
	public LocalDateTime getTime() {
		return LocalDateTime.now();
	}
	
}

