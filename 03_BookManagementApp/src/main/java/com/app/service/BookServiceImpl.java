package com.app.service;


import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.app.dto.Book;

@Service
public class BookServiceImpl implements BookService {
	
	private static List<Book> data;
	
	static {
		
		data = new ArrayList<>();
		
		data.add(new Book(1,"A",500));
		data.add(new Book(2,"B",1000));
		data.add(new Book(3,"C",558));
		data.add(new Book(4,"D",448));
		data.add(new Book(5,"E",254));
		data.add(new Book(6,"F",530));
		data.add(new Book(7,"G",540));
		data.add(new Book(8,"H",503));
		data.add(new Book(9,"I",220));
		
		
	}

	@Override
	public Book addNew(Book book) {
		// TODO Auto-generated method stub
		data.add(book);
		return book;
	}

	@Override
	public List<Book> getAllBooks() {
		// TODO Auto-generated method stub
		return data;
	}

	@Override
	public Book getBookById(int id) {
		// TODO Auto-generated method stub
		Optional<Book> book = data.stream().filter(n->n.getBookId()==id).findAny();
		if(book.isPresent()) return book.get();
		
		return null;
	}

	@Override
	public Book updateBook(Book bk) {
		// TODO Auto-generated method stub
		int id = bk.getBookId();
		Optional<Book> book = data.stream().filter(n->n.getBookId()==id).findAny();
		if(book.isPresent())
		{
			book.get().setName(bk.getName());
			book.get().setPrice(bk.getPrice());
			
			return book.get();
		}
		return null;
	}

	@Override
	public boolean deleteBookById(int id) {
		// TODO Auto-generated method stub
		Optional<Book> book = data.stream().filter(n->n.getBookId()==id).findAny();
		if(book.isPresent())
		{
			data.remove(book.get());
			return true;
		}
		return false;
	}
	
	
	
	

	
	
	
	
	
	
		
	

}
