package com.bookstore.clientapp;

import java.util.List;
import java.util.Scanner;

import com.bookstore.model.Book;
import com.bookstore.service.*;

public class BookStore {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Service s = new ServiceImp();
		
		do {
			System.out.println("1. Add new book");
			System.out.println("2. View All Book");		
			System.out.println("3. Search Book By Id");
			System.out.println("4. Delete Book By Id");
			System.out.println("5. Update Book Details By Id");
			System.out.println("6. Count Number Of Books");
			System.out.println("7. Count Books By Same Price");
			System.out.println("8. Show Books Authorwise");
			System.out.println("9. Exit");
			showline();
			System.out.println("Enter Your Choice : ");
			int ch = sc.nextInt();
			
			switch(ch) {
			case 1:
				System.out.print("Book Id : ");
				int id = sc.nextInt(); sc.nextLine();
				System.out.print("Book Name : ");
				String name = sc.nextLine();
				System.out.print("Book Author : ");
				String author = sc.nextLine();
				System.out.print("Book Price : ");
				int price = sc.nextInt();
				
				Book book = new Book(id, name, price, author);
				boolean res = s.addBook(book);
				if(res) {
					System.out.println("Book Added Successfully");
				}else {
					System.out.println("Book Not Added");
				}
				break;
				
			case 2:
				List books = s.getAllBooks();
				for(Object o : books) {
					Book b = (Book)o;
					showBook(b);
				}
				break;
				
			case 3:
				System.out.print("Enter Book Id : ");
				id = sc.nextInt();
				Book b = s.searchById(id);
				if(b!=null) {
					showBook(b);
				}else {
					System.out.println("Book Not Found");
				}
				break;
				
			case 4:
				System.out.print("Enter Book Id : ");
				id = sc.nextInt();
				res = s.deleteBook(id);
				if(res) {
					System.out.println("Book Deleted");
				}else {
					System.out.println("Book Not Found");
				}
				break;
				
			case 5:
				System.out.print("Enter Book Id : ");
				id = sc.nextInt();
				book = s.updateBookDetails(id);
				if(book!=null) {
					System.out.print("Enter Book Name : ");
					sc.nextLine();
					name = sc.nextLine();
					System.out.print("Enter Book Price : ");
					price = sc.nextInt();
					System.out.print("Enter Book Author : ");
					sc.nextLine();
					author = sc.nextLine();
					
					book.setAuthor(author);
					book.setName(name);
					book.setPrice(price);
					System.out.println("Book Updated Successfully");
				}else {
					System.out.println("Book Not Found");
				}
				break;
				
			case 6:
				System.out.println("Number Of Books : "+s.getCountOfBooks());
				break;
				
			case 7:
				System.out.print("Enter Book Price : ");
				price = sc.nextInt();
				System.out.println("Number of Books of Price "+price+" is "+s.getCountOfBooksByPrice(price));
				break;
				
			case 8:
				System.out.print("Enter Book Author : ");
				sc.nextLine();
				author = sc.nextLine();
				books = s.getAuthorBooks(author);
				for(Object ob : books) {
					b = (Book)ob;
					showBook(b);
				}
				break;
				
			case 9:
				System.exit(0);
				
				default:
					System.out.println("Wrong Choice Entered");
			}
			
		}while(true);
	}
	
	private static void showBook(Book b) {
		System.out.println("Book Id : "+b.getId());
		System.out.println("Book Name : "+b.getName());
		System.out.println("Book Price : "+b.getPrice());
		System.out.println("Book Author : "+b.getAuthor());
	}
	public static void showline() {
		System.out.println("--------------------------------------");
	}

}
