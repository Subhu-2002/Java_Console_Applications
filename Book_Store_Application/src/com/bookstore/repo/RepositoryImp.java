package com.bookstore.repo;

import java.util.ArrayList;
import java.util.List;

import com.bookstore.model.Book;

public class RepositoryImp implements Repository{
	List books = new ArrayList<>();
	@Override
	public boolean addBook(Book b) {
		return books.add(b);
	}
	@Override
	public List getAllBooks() {
		return books;
	}
	@Override
	public Book searchById(int id) {
		return searchBookById(id);
	}
	@Override
	public boolean deleteBook(int id) {
		Book b = searchBookById(id);
		return books.remove(b);
	}
	
	private Book searchBookById(int id) {
		for(Object ob : books) {
			Book b = (Book)ob;
			if(b.getId()==id) {
				return b;
			}
		}
		return null;
	}
	@Override
	public Book updateBookDetails(int id) {
		return searchBookById(id);
	}
	@Override
	public int getCountOfBooks() {
		return books.size();
	}
	@Override
	public int getCountOfBooksByPrice(int price) {
		int count = 0;
		for(Object ob : books) {
			Book b = (Book)ob;
			if(b.getPrice()==price) {
				count++;
			}
		}
		return count;
	}
	@Override
	public List getAuthorBooks(String author) {
		List list = new ArrayList<>();
		for(Object ob : books) {
			Book b = (Book)ob;
			if(b.getAuthor().equals(author)) {
				list.add(b);
			}
		}
		return list;
	}

}
