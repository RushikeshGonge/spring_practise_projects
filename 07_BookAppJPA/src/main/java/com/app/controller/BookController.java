package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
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

import com.app.dto.Book;
import com.app.service.BookService;

@RestController
public class BookController {

	@Autowired
	private BookService service;
	
	@GetMapping("/allBooks")
	public ResponseEntity<List<Book>> getAllBooks()
	{
		return new ResponseEntity<List<Book>>(service.getAllBooks(),HttpStatus.OK);
	}
	
	@PostMapping()
	public ResponseEntity<Book> addNewBook(@RequestBody Book book)
	{
		 return new ResponseEntity<Book>(service.addNew(book),HttpStatus.ACCEPTED);
		
	}
	
	@GetMapping("/bookById/{id}")
	public ResponseEntity<Book> findById(@PathVariable("id") int bookId)
	{
		Book book = service.getBookById(bookId);
		if(book != null) return new ResponseEntity<Book>(book,HttpStatus.OK);
		else return new ResponseEntity<Book>(book,HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/book/{id}")
	public String deleteStock(@PathVariable("id") int bookId)
	{
		boolean temp = service.deleteBookById(bookId);
		if(temp == true) return "Book Deleted";
		else return "Book does not exist";
	}
	
	@GetMapping("load")
	public String loadData()
	{
		service.load();
		return "Data loaded successfully...";
	}
	
	@PutMapping("updateBook")
	public String updateBook(@RequestBody Book book)
	{
		service.updateBook(book);
		return "Book updated successfully...";
	}
	
	
}
