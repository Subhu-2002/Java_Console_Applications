package com.bookstore.repo;

import java.util.List;

import com.bookstore.model.Book;

public interface Repository {
	boolean addBook(Book b);
	List getAllBooks();
	Book searchById(int id);
	boolean deleteBook(int id);
	Book updateBookDetails(int id);
	int getCountOfBooks();
	int getCountOfBooksByPrice(int price);
	List getAuthorBooks(String author);
}
