package library;

import java.util.Scanner;

public class LibraryController {

	// Attributes
	private final Library library;
	private final Scanner input;
	private final FileHandling fileHandling;
	private final Librarian librarian;
	private final InputHelper inputHelper;
	
	// Constructor
	public LibraryController() {
		library = new Library();
		input = new Scanner(System.in);
		inputHelper = new InputHelper(input);
		fileHandling = new FileHandling();
		librarian = library.getLibrarian();
		
		fileHandling.initialiseFiles();
		fileHandling.loadAll(library);
	}
	
	// Start the programme
	public void start() {
		System.out.println("Welcome to our Library Management System!");
		mainMenu();
	}
	
	// Display main menu
	public void mainMenu() {
		int choice;
		
		do {
			System.out.println("\n========================================");
			System.out.println("        LIBRARY MANAGEMENT SYSTEM");
			System.out.println("========================================");
			System.out.println("  1. Book Management");
			System.out.println("  2. Member Management");
			System.out.println("  3. Loan Management");
			System.out.println("  0. Exit");
			System.out.println("----------------------------------------");
			
			choice = inputHelper.readInt("Enter your choice: ");
			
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
			System.out.println("\n========================================");
			System.out.println("            BOOK MANAGEMENT");
			System.out.println("========================================");
			System.out.println("1. Add Book");
			System.out.println("2. Search Book");
			System.out.println("3. Update Book");
			System.out.println("4. Remove Book");
			System.out.println("5. View All Books");
			System.out.println("0. Back to Main Menu");
			System.out.println("--------------------");
			
			choice = inputHelper.readInt("Enter your choice: ");
			
			switch (choice) {
				
				case 1:
					Book.addBook(inputHelper, librarian, library, fileHandling);
					inputHelper.pause();
					break;
					
				case 2:
					Book.searchBook(inputHelper, library);
					inputHelper.pause();
					break;
				
				case 3:
					Book.updateBook(inputHelper, librarian, library, fileHandling);
					inputHelper.pause();
					break;
					
				case 4:
					Book.removeBook(inputHelper, librarian, library, fileHandling);
					inputHelper.pause();
					break;
					
				case 5:
					Book.viewAllBooks(library);
					inputHelper.pause();
					break;
					
				case 0:
					System.out.println("Returning to Main Menu...");
					break;
					
				default:
					System.out.println("Invalid choice!");
					inputHelper.pause();
					
			}
			
		} while (choice != 0);
	}
	
	// Display member management menu
	public void memberMenu () {
		int choice;
		
		do {
			System.out.println("\n========================================");
			System.out.println("            MEMBER MANAGEMENT");
			System.out.println("========================================");
			System.out.println("1. Register Student Member");
			System.out.println("2. Register Staff Member");
			System.out.println("3. Search Member");
			System.out.println("4. Remove Member");
			System.out.println("5. View All Members");
			System.out.println("0. Back to Main Menu");
			System.out.println("--------------------------");
			
			choice = inputHelper.readInt("Enter your choice: ");
			
			switch (choice) {
			
				case 1:
					Member.registerStudent(inputHelper, librarian, library, fileHandling);
					inputHelper.pause();
					break;
					
				case 2: 
					Member.registerStaff(inputHelper, librarian, library, fileHandling);
					inputHelper.pause();
					break;
					
				case 3:
					Member.searchMember(inputHelper, library);
					inputHelper.pause();
					break;
					
				case 4:
					Member.removeMember(inputHelper, librarian, library, fileHandling);
					inputHelper.pause();
					break;
					
				case 5:
					Member.viewAllMembers(library);
					inputHelper.pause();
					break;
					
				case 0:
					System.out.println("Returning to Main Menu....");
					break;
					
				default:
					System.out.println("Invalid choice!");
					inputHelper.pause();
			}
		} while (choice != 0);
	}
	
	// Display Loan management menu
	public void loanMenu() {
		int choice;
		
		do {
			System.out.println("\n========================================");
			System.out.println("            LOAN MANAGEMENT");
			System.out.println("========================================");
			System.out.println("1. Borrow Book");
			System.out.println("2. Return Book");
			System.out.println("3. Search Loan");
			System.out.println("4. View All Loans");
			System.out.println("0. Back to Main Menu");
			System.out.println("--------------------");
			
			choice = inputHelper.readInt("Enter your choice: ");
			
			switch (choice) {
				
				case 1:
					Loan.borrowBook(inputHelper, librarian, library, fileHandling);
					inputHelper.pause();
					break;
					
				case 2:
					Loan.returnBook(inputHelper, librarian, library, fileHandling);
					inputHelper.pause();
					break;
					
				case 3:
					Loan.searchLoan(inputHelper, library);
					inputHelper.pause();
					break;
					
				case 4:
					Loan.viewAllLoans(library);
					inputHelper.pause();
					break;
					
				case 0:
					System.out.println("Returning to Main Menu");
					break;
					
				default:
					System.out.println("Invalid choice!");
					inputHelper.pause();
			}
			
		} while (choice != 0);
	}
}
