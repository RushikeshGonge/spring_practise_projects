package com.app.service;

import java.util.List;

import com.app.dto.Book;

public interface BookService {
	public Book addNew(Book book);
	public List<Book> getAllBooks();
	public Book getBookById(int id);
	public Book updateBook(Book emp);
	public boolean deleteBookById(int id);
	public void load();

}
