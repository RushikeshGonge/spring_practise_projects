package com.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/book")
public class Book {

	private int a = 10;
	
	@GetMapping("/getBook")
	public String getBookName()
	{
		int y = 20;
		return "Java";
	}
}
