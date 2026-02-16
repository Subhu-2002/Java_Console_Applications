package com.bookstore.service;

import java.util.List;
import java.util.Vector;

import com.bookstore.model.*;
import com.bookstore.repo.*;

public class ServiceImp implements Service{

	Repository r = new RepositoryImp();
	@Override
	public boolean addBook(Book b) {
		return r.addBook(b);
		
	}
	@Override
	public List getAllBooks() {
		return r.getAllBooks();
	}
	@Override
	public Book searchById(int id) {
		return r.searchById(id);
	}
	@Override
	public boolean deleteBook(int id) {
		return r.deleteBook(id);
	}
	@Override
	public Book updateBookDetails(int id) {
		return r.updateBookDetails(id);
	}
	@Override
	public int getCountOfBooks() {
		return r.getCountOfBooks();
	}
	@Override
	public int getCountOfBooksByPrice(int price) {
		return r.getCountOfBooksByPrice(price);
	}
	@Override
	public List getAuthorBooks(String author) {
		return r.getAuthorBooks(author);
	}

	
	
}
