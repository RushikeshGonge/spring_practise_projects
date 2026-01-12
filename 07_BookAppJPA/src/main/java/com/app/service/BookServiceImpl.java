package com.app.service;


import java.lang.StackWalker.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dto.Book;
import com.app.repo.BookRepo;

@Service
public class BookServiceImpl implements BookService {
	
	@Autowired
	private BookRepo repo;
	
	@Override
	public Book addNew(Book book) {
		// TODO Auto-generated method stub
		repo.save(book);
		return book;
	}

	@Override
	public List<Book> getAllBooks() {
		// TODO Auto-generated method stub
		 return repo.findAll();
		
	}

	@Override
	public Book getBookById(int id) {
		// TODO Auto-generated method stub
		Optional<Book> book=repo.findById(id);
		if(book.isPresent())
		{
			return book.get();
		}
		return null;
		
	}

	@Override
	public Book updateBook(Book book) {
		// TODO Auto-generated method stub
		int id = book.getBookId();
		if(repo.existsById(id))
		{
			Book temp = repo.findById(id).get();
			
			temp.setBookId(book.getBookId());
			temp.setName(book.getName());
			temp.setPrice(book.getPrice());
			
			return temp;
			
		}
		return null;
	}

	@Override
	public boolean deleteBookById(int id) {
		// TODO Auto-generated method stub
		if(repo.existsById(id))
		{
			repo.deleteById(id);
			return true;
		}
		return false;
	}
	
	@Override
	public void load() {
		// TODO Auto-generated method stub
		
		List<Book> data;
		data = new ArrayList<>();
		
		data.add(new Book("A",500));
		data.add(new Book("B",1000));
		data.add(new Book("C",558));
		data.add(new Book("D",448));
		data.add(new Book("E",254));
		data.add(new Book("F",530));
		data.add(new Book("G",540));
		data.add(new Book("H",503));
		data.add(new Book("I",220));
		
		
		repo.saveAll(data);
			
	}
	
	
	
	

	
	
	
	
	
	
		
	

}
