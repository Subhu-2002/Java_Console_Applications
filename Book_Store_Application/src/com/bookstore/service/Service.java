package com.bookstore.service;

import java.util.List;

import com.bookstore.model.Book;

public interface Service {

	boolean addBook(Book book);

	List getAllBooks();

	Book searchById(int id);

	boolean deleteBook(int id);

	Book updateBookDetails(int id);

	List getAuthorBooks(String author);

	int getCountOfBooks();

	int getCountOfBooksByPrice(int price);

}
