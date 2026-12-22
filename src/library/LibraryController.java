package library;

import java.util.Scanner;
import java.time.LocalDate;

public class LibraryController {

	// Attributes
	private final Library library;
	private final Scanner input;
	
	// Constructor
	public LibraryController() {
		library = new Library();
		input = new Scanner(System.in);
	}
	
	// Start the programme
	public void start() {
		System.out.println("Welcome to our Library Management System!");
		System.out.println("                                         ");
		mainMenu();
	}
	
	// Display main menu
	public void mainMenu() {
		int choice;
		
		do {
			System.out.println("Library Management System");
			System.out.println("                         ");
			System.out.println("1. Book Management");
			System.out.println("2. Member Management");
			System.out.println("3. Loan Management");
			System.out.println("0. Exit");
			System.out.println("                          ");
			
			System.out.print("Enter your choice: ");
			choice = input.nextInt();
			input.nextLine();
			
			switch (choice) {
			
				case 1:
					bookMenu();
					break;
					
				case 2:
					System.out.println("\nMember Management");
					break;
					
				case 3:
					System.out.println("\nLoan Management");
					break;
				
				case 0:
					System.out.println("Thank you so much!");
					break;
					
				default:
					System.out.println("Invalid choice!");
			}
			
		} while (choice != 0);
	}
	
	// Display book management menu
	public void bookMenu() {
		int choice;
		
		do {
			System.out.println("\nBook Management\n");
			System.out.println("1. Add Book");
			System.out.println("2. Search Book");
			System.out.println("3. Update Book");
			System.out.println("4. Remove Book");
			System.out.println("5. View All Books");
			System.out.println("0. Back to Main Menu");
			
			System.out.print("\nEnter your choice: ");
			choice = input.nextInt();
			input.nextLine();
			
			switch (choice) {
				
				case 1:
					addBook();
					break;
					
				case 2:
					searchBook();
					break;
				
				case 3:
					updateBook();
					break;
					
				case 4:
					removeBook();
					break;
					
				case 5:
					library.viewAllBooks();
					break;
					
				case 0:
					System.out.println("Returning to Main Menu...");
					break;
					
				default:
					System.out.println("Invalid choice!");
					
			}
			
		} while (choice != 0);
	}
	
	// Receive book details from user
	public void addBook() {
		System.out.println("\nAdd Book\n");
		
		System.out.print("Enter Book ID: ");
		String bookId = input.nextLine();
		
		System.out.print("Enter Title: ");
		String title = input.nextLine();
		
		System.out.print("Enter Author: ");
		String author = input.nextLine();
		
		System.out.print("Enter Genre: ");
		String genre = input.nextLine();
		
		System.out.print("Enter Publisher: ");
		String publisher = input.nextLine(); 
		
		System.out.print("Enter Publication Date (YYYY-MM-DD): ");
		LocalDate publicationDate = LocalDate.parse(input.nextLine());
		
		System.out.print("Enter Price (RM): ");
		double price = input.nextDouble();
		
		System.out.print("Enter Stock Quantity: ");
		int stockQuantity = input.nextInt();
		input.nextLine();
		
		// Create Book object
		Book book = new Book(bookId, title, author, genre, publisher, publicationDate, price, stockQuantity, 0);
		
		// Add book to library
		library.addBook(book);
	}
	
	//Search for a book using bookId
	public void searchBook() {
		System.out.println("\nSearch Book\n");
		
		System.out.print("Enter Book ID: ");
		String bookId = input.nextLine();
		
		// Search for the book
		Book book = library.searchBook(bookId);
		
		// Check whether the book exists
		if (book == null) {
			System.out.println("Book not found!");
		} else {
			System.out.println(book);
		}
	}
	
	// Update existing book information
	public void updateBook() {
		System.out.println("\nUpdate Book\n");
		
		System.out.println("Enter Book ID: ");
		String bookId = input.nextLine();
		
		// Check whether the book exists
		Book book = library.searchBook(bookId);
		
		if (book == null) {
			System.out.println("Book not found!");
		} else {
			System.out.print("Enter New Title: ");
			String title = input.nextLine();
			
			System.out.print("Enter New Author: ");
			String author = input.nextLine();
			
			System.out.print("Enter New Genre: ");
			String genre = input.nextLine();
			
			// Update book information
			library.updateBook(bookId, title, author, genre);
		}
	}
	
	// Remove an existing book
	public void removeBook() {
		System.out.println("\nRemove Book\n");
		
		System.out.print("Enter Book ID: ");
		String bookId = input.nextLine();
		
		// Call the removeBook method in Library.java
		library.removeBook(bookId);
	}
}
