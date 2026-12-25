package library;

import java.util.ArrayList;
import java.time.LocalDate;

public class Library {

	// Attributes
	private final ArrayList<Book> books;
	private final ArrayList<Member> members;
	private final ArrayList<Loan> loans;
	private final Librarian librarian;
	
	// Constructors
	public Library() {
		books = new ArrayList<Book>();
		members = new ArrayList<Member>();
		loans = new ArrayList<Loan>();
		librarian = new Librarian(this); // this refers to current library object
	}
	
	public ArrayList<Book> getBooks() {
		return new ArrayList<>(books);
	}
	
	public ArrayList<Member> getMembers() {
		return new ArrayList<>(members);
	}
	
	public ArrayList<Loan> getLoans() {
		return new ArrayList<>(loans);
	}
	
	public Librarian getLibrarian() {
		return librarian;
	}
	
	// Restore book records from file
	void restoreBook(Book book) {
		books.add(book);
	}
	
	// Restore member records from file
	void restoreMember(Member member) {
		members.add(member);
	}
	
	// Restore loan records from file
	void restoreLoan(Loan loan) {
		loans.add(loan);
	}
	
	// Add new book
	public void addBook(Book book) { //Book is data type, book is name
		// Check whether the Book object is valid
		if (book == null) {
			System.out.println("Invalid book");
			
		// Check whether the book ID already exists
		} else if (searchBook(book.getBookID()) != null) {
			System.out.println("Book ID already exists");
		} else {
			// Store the book in the ArrayList
			books.add(book);
			System.out.println("Book added successfully");
		}
	}
	
	public Book searchBook(String bookId) {
		for (Book book : books) { //for every Book object inside books ArrayList, temp refer to that object as book first
			if (book.getBookID().equals(bookId)) {
				return book;
			}
		}
		return null; //no matching found
	}
	
	public void removeBook(String bookId) {
		Book book = searchBook(bookId);
		
		if (book == null) {
			System.out.println("Book not found");
			
		// Check whether the book is currently borrowed
		} else if (book.getBorrowed_books() > 0) {
			System.out.println("Cannot remove a borrowed book");
		} else if (hasBookLoans(bookId)) {
			
			System.out.println("Cannot remove a book with loan history");
			
		} else {
			// Remove the book from the ArrayList
			books.remove(book);
			System.out.println("Book removed successfully");
		}
	}
	
	public void updateBook(String bookId, String title, String author, String genre) {
		Book book = searchBook(bookId);
		
		if (book == null) {
			System.out.println("Book not found");
		} else {
			book.setTitle(title);
			book.setAuthor(author);
			book.setGenre(genre);
			
			System.out.println("Book updated successfully");
		}
	}
	
	public void viewAllBooks() {
		if (books.isEmpty()) {
			System.out.println("No books available");
		} else {
			for (Book book : books) { //book is array, books is object
				System.out.println(book);
			}
		}
	}
	
	// Search for a member by ID
	public Member searchMember(String memberId) {
		for (Member member : members) { //member is array, members is object
			if (member.getMemberId().equals(memberId)) {
				return member;
			}
		}
		return null;
	}
	
	// Register a new member
	public void registerMember (Member member) {
		// Check whether the Member object is valid
		if (member == null) {
			System.out.println("Invalid member");
			
		// Check whether the member ID already exists
		} else if (searchMember(member.getMemberId()) != null) {
			System.out.println("Member ID already exists");
		} else {
			// Store the member in the ArrayList
			members.add(member);
			System.out.println("Member registered successfully");
		}
	}
	
	// Remove an existing member
	public void removeMember(String memberId) {
		Member member = searchMember(memberId);
		
		if (member == null) {
			System.out.println("Member not found");	
			
		// Check whether the member has active loans
		} else if (countActiveLoans(memberId) > 0) {
			System.out.println("Cannot remove member with active loans");
		} else if (hasMemberLoans(memberId)) {
			
			System.out.println("Cannot remove member with loan history.");
			
		} else {
			// Remove the member from the ArrayList
			members.remove(member);
			System.out.println("Member removed successfully.");
		}
	}
	
	// Display all registered members
	public void viewAllMembers() {
		if (members.isEmpty()) {
			System.out.println("No registered members");
		} else {
			for (Member member : members) {
				System.out.println(member);
			}
		}
	}
	
	// Search for a loan by its ID
	public Loan searchLoan(String loanId) {
		for (Loan loan : loans) {
			if (loan.getLoanID().equals(loanId)) {
				return loan;
			}
		}
		return null;
	}
	
	// Count a member's active loans
	public int countActiveLoans(String memberId) {
		int count = 0;
		
		for (Loan loan : loans) {
			if (loan.getMemberID().equals(memberId) && !loan.isReturned()) {
				count++;
			}
		}
		return count;
	}
	
	// Check whether a book has any loan records
	public boolean hasBookLoans(String bookId) {
		for (Loan loan : loans) {
			if (loan.getBook().getBookID().equals(bookId)) {
				return true;
			}
		}
		
		return false;
	}
	
	// Check whether a member has any loan records
	public boolean hasMemberLoans(String memberId) {
		for (Loan loan : loans) {
			if (loan.getMemberID().equals(memberId)) {
				return true;
			}
		}
		
		return false;
	}
	
	// Check whether a member already borrowed the book
	public boolean hasActiveBookLoan(String bookId, String memberId) {
		for (Loan loan : loans) {
			if (loan.getBook().getBookID().equals(bookId) && loan.getMemberID().equals(memberId) && !loan.isReturned()) {
				return true;
			}
		}
		return false;
	}
	
	// Borrow a book
	public void borrowBook(String loanId, String bookId, String memberId) {
		// Search for the member and book
		Member member = searchMember(memberId);
		Book book = searchBook(bookId);
		
		// Search whether the member exists
		if (member == null) {
			System.out.println("Member not found");
		
		// Check whether the book exists
		} else if (book == null) {
			System.out.println("Book not found");
			
		// Check for duplicate loan ID
		} else if (searchLoan(loanId) != null) {
			System.out.println("Loan ID already exists");
			
		} else if (hasActiveBookLoan(bookId, memberId)) {
			System.out.println("Member has already borrowed this book");
			
		// Check borrowing limit
		} else if (countActiveLoans(memberId) >= member.getBorrowingLimit()) {			
			System.out.println("Borrowing limit reached.");
			
		} else if (!book.isAvailable()) {			
			System.out.println("Book is unavailable");
			
		} else {
			
			// Get today's date
			LocalDate borrowDate = LocalDate.now(); //LocalDate.now() is retrieves today's date
			
			// Get the member's loan duration
			int loanDays = member.getLoanDuration();
			
			// Create a Loan object
			Loan loan = new Loan(loanId, book, member, borrowDate, loanDays);
			
			// Update the member's borrowed books and book quantity
			member.borrowBook(book);

			// Store the loan record
			loans.add(loan);
			
			// Display confirmation
			System.out.println("Book borrowed successfully");
			System.out.println("Due date: " + loan.getDueDate());
		}
	}
	

	// Return a borrowed book
	public void returnBook(String loanId) {

	    // Search for the loan
	    Loan loan = searchLoan(loanId);

	    // Check whether the loan exists
	    if (loan == null) {
	        System.out.println("Loan not found");

	    // Check whether the book is already returned
	    } else if (loan.isReturned()) {
	        System.out.println("Book already returned");

	    } else {

	        // Retrieve the Book object
	        Book book = loan.getBook();

	        // Retrieve the Member object
	        Member member = searchMember(loan.getMemberID());

	        // Check whether the member exists
	        if (member == null) {
	            System.out.println("Member not found");
	            return;
	        }

	        // Update member's borrowed books and book quantity
	        member.returnBook(book);

	        // Record the return date
	        loan.returnLoan(LocalDate.now());

	        // Display confirmation and fine
	        System.out.println("Book returned successfully");
	        System.out.println("Fine: RM " + loan.getFine());
	    }
	}

	
	// Display all loan records
	public void viewAllLoans() {
		// Check whether the ArrayList is empty
		if (loans.isEmpty()) {
			System.out.println("No loan records found");
		} else {
			// Display every loan record
			for (Loan loan : loans) {
				System.out.println(loan);
				System.out.println("===========================");
			}
		}
	}
}
