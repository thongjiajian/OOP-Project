package library;

import java.util.Scanner;
import java.time.LocalDate;

public class LibraryController {

	// Attributes
	private final Library library;
	private final Scanner input;
	private final FileHandling fileHandling;
	
	// Constructor
	public LibraryController() {
		library = new Library();
		input = new Scanner(System.in);
		fileHandling = new FileHandling();
		
		fileHandling.initialiseFiles();
		fileHandling.loadAll(library);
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
					memberMenu();
					break;
					
				case 3:
					loanMenu();
					break;
				
				case 0:
					fileHandling.saveAll(library);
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
		fileHandling.saveBooks(library.getBooks());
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
			fileHandling.saveBooks(library.getBooks());
		}
	}
	
	// Remove an existing book
	public void removeBook() {
		System.out.println("\nRemove Book\n");
		
		System.out.print("Enter Book ID: ");
		String bookId = input.nextLine();
		
		// Call the removeBook method in Library.java
		library.removeBook(bookId);
		fileHandling.saveBooks(library.getBooks());
	}
	
	// Display member management menu
	public void memberMenu () {
		int choice;
		
		do {
			System.out.println("\nMember Management\n");
			System.out.println("1. Register Student Member");
			System.out.println("2. Register Staff Member");
			System.out.println("3. Search Member");
			System.out.println("4. Remove Member");
			System.out.println("5. View All Members");
			System.out.println("0. Back to Main Menu");
			
			System.out.print("\nEnter your choice: ");
			choice = input.nextInt();
			input.nextLine();
			
			switch (choice) {
			
				case 1:
					registerStudent();
					break;
					
				case 2: 
					registerStaff();
					break;
					
				case 3:
					searchMember();
					break;
					
				case 4:
					removeMember();
					break;
					
				case 5:
					library.viewAllMembers();
					break;
					
				case 0:
					System.out.println("Returning to Main Menu....");
					break;
					
				default:
					System.out.println("Invalid choice!");
			}
		} while (choice != 0);
	}
	
	// Register a new student member
	public void registerStudent() {
		System.out.println("\nRegister Student Member\n");
		
		System.out.print("Enter Member ID: ");
		String memberId = input.nextLine();
		
		System.out.print("Enter Member Name: ");
		String memberName = input.nextLine();
		
		System.out.print("Enter Member Email: ");
		String memberEmail = input.nextLine();
		
		// Create student member object
		StudentMember student = new StudentMember(memberId, memberName, memberEmail);
		
		// Register student in library
		library.registerMember(student);
		
		fileHandling.saveMembers(library.getMembers());
	}
	
	// Register a new staff member
	public void registerStaff() {
		System.out.println("\nRegister Staff Member\n");
		
		System.out.print("Enter Member ID: ");
		String memberId = input.nextLine();
		
		System.out.print("Enter Member Name: ");
		String memberName = input.nextLine();
		
		System.out.print("Enter Member Email: ");
		String memberEmail = input.nextLine();
		
		// Create staff member object
		StaffMember staff = new StaffMember(memberId, memberName, memberEmail);
		
		// Register staff in library
		library.registerMember(staff);
		
		fileHandling.saveMembers(library.getMembers());
	}
	
	// Search for an existing member
	public void searchMember() {
		System.out.println("\nSearch Member\n");
		
		System.out.println("Enter Member ID: ");
		String memberId = input.nextLine();
		
		// Search for member
		Member member = library.searchMember(memberId);
		
		// Check whether member exists
		if (member == null) {
			System.out.println("Member not found!");
		} else {
			System.out.println(member);
		}
	}
	
	// Remove an existing member
	public void removeMember() {
		System.out.println("\nRemove Member\n");
		
		System.out.print("Enter Member ID: ");
		String memberId = input.nextLine();
		
		// Remove member from library
		library.removeMember(memberId);
		fileHandling.saveMembers(library.getMembers());
	}
	
	// Display Loan management menu
	public void loanMenu() {
		int choice;
		
		do {
			System.out.println("\nLoan Management\n");
			System.out.println("1. Borrow Book");
			System.out.println("2. Return Book");
			System.out.println("3. Search Loan");
			System.out.println("4. View All Loans");
			System.out.println("0. Back to Main Menu");
			
			System.out.println("\nEnter your choice: ");
			choice = input.nextInt();
			input.nextLine();
			
			switch (choice) {
				
				case 1:
					borrowBook();
					break;
					
				case 2:
					returnBook();
					break;
					
				case 3:
					searchLoan();
					break;
					
				case 4:
					library.viewAllLoans();
					break;
					
				case 0:
					System.out.println("Returning to Main Menu");
					break;
					
				default:
					System.out.println("Invalid choice!");
			}
			
		} while (choice != 0);
	}
	
	// Allow a member to borrow a book
	public void borrowBook() {
		System.out.println("\nBorrow Book\n");
		
		System.out.println("Enter Loan ID: ");
		String loanId = input.nextLine();
		
		System.out.println("Enter Book ID: ");
		String bookId = input.nextLine();
		
		System.out.println("Enter Member ID: ");
		String memberId = input.nextLine();
		
		// Process borrowing
		library.borrowBook(loanId, bookId, memberId);
		fileHandling.saveLoans(library.getLoans());
		fileHandling.saveBooks(library.getBooks());
	}
	
	// Allow a member to return a book
	public void returnBook() {
		System.out.println("\nReturn Book\n");
		
		System.out.print("Enter Loan ID: ");
		String loanId = input.nextLine();
		
		// Process book return
		library.returnBook(loanId);
		fileHandling.saveLoans(library.getLoans());
		fileHandling.saveBooks(library.getBooks());
	}
	
	// Search for an existing loan
	public void searchLoan() {
		System.out.println("\nSearch Loan\n");
		
		System.out.print("Enter Loan ID: ");
		String loanId = input.nextLine();
		
		// Search for Loan
		Loan loan = library.searchLoan(loanId);
		
		// Check whether loan exists
		if (loan == null) {
			System.out.println("Loan not found!");
		} else {
			System.out.println(loan);
		}
	}	
}
