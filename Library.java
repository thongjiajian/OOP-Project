package library;

import java.awt.print.Book;
import java.util.ArrayList;

public class Library {

	// Attributes
	private final ArrayList<Book> books;
	private final ArrayList<Member> members;
	private final ArrayList<Loan> loans;
	
	// Constructors
	public Library() {
		books = new ArrayList<Book>();
		members = new ArrayList<Member>();
		loans = new ArrayList<Loan>();
	}
	
	// Add new book
	public void addBook(Book book) { //Book is data type, book is name
		books.add(book); //books is ArrayList, book is object
	}
	
	public Book searchBook(String bookId) {
		for (Book book : books) {
			if (book.getBookID().equals(bookId)) {
				return book;
			}
		}
		return null;
	}
}
