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
		addBook(book);
	}
	
	// Restore member records from file
	void restoreMember(Member member) {
		registerMember(member);
	}
	
	// Restore loan records from file
	void restoreLoan(Loan loan) {
	    if (searchLoan(loan.getLoanID()) != null) {
	        throw new IllegalArgumentException("Duplicate Loan ID: " + loan.getLoanID());
	    }

	    loans.add(loan);
	}
	
	void validateBorrowedQuantities() {
	    for (Book book : books) {
	        int activeLoans = 0;

	        for (Loan loan : loans) {
	            if (!loan.isReturned() && loan.getBook() == book) {
	                activeLoans++;
	            }
	        }

	        if (book.getBorrowed_books() != activeLoans) {
	            throw new IllegalStateException(
	                    "Borrowed quantity does not match active loans for book "
	                            + book.getBookID());
	        }
	    }
	}
	
	// Add new book
	public void addBook(Book book) {

	    if (book == null) {
	        throw new IllegalArgumentException("Invalid book");
	    }

	    if (searchBook(book.getBookID()) != null) {
	        throw new IllegalArgumentException("Book ID already exists");
	    }

	    books.add(book);
	}
	
	public Book searchBook(String bookId) {
		for (Book book : books) { //for every Book object inside books ArrayList, temp refer to that object as book first
			if (book.getBookID().equalsIgnoreCase(bookId)) {
				return book;
			}
		}
		return null; //no matching found
	}
	
	// Search books by ID or title
	public ArrayList<Book> searchBooks(String keyword) {
		ArrayList<Book> results = new ArrayList<>();
		
		for (Book book : books) {
			if (book.getBookID().equalsIgnoreCase(keyword) || book.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
				results.add(book);
			}
		}
		return results;
	}
	
	// Remove an existing book
	public void removeBook(String bookId) {
	    Book book = searchBook(bookId);

	    if (book == null) {
	        throw new IllegalArgumentException("Book not found");
	    }

	    if (book.getBorrowed_books() > 0) {
	        throw new IllegalStateException("Cannot remove a borrowed book");
	    }

	    if (hasBookLoans(bookId)) {
	        throw new IllegalStateException(
	                "Cannot remove a book with loan history");
	    }

	    books.remove(book);

	}
	
	// Update existing book information
	public void updateBook(String bookId, String title, String author,
	        String genre, String publisher, LocalDate publicationDate,
	        double price, int stockQuantity) {

	    Book book = searchBook(bookId);

	    if (book == null) {
	        throw new IllegalArgumentException("Book not found.");
	    }

	    book.updateDetails(title, author, genre, publisher,
	            publicationDate, price, stockQuantity);
	}
	
	// Search for a member by ID
	public Member searchMember(String memberId) {
		for (Member member : members) { //member is array, members is object
			if (member.getMemberId().equalsIgnoreCase(memberId)) {
				return member;
			}
		}
		return null;
	}
	
	// Search members by ID or name
	public ArrayList<Member> searchMembers(String keyword) {
	    ArrayList<Member> results = new ArrayList<>();

	    for (Member member : members) {
	        if (member.getMemberId().equalsIgnoreCase(keyword) ||
	            member.getMemberName().toLowerCase()
	                .contains(keyword.toLowerCase())) {

	            results.add(member);
	        }
	    }

	    return results;
	}
	
	// Register a new member
	public void registerMember(Member member) {

	    if (member == null) {
	        throw new IllegalArgumentException("Invalid member");
	    }

	    if (searchMember(member.getMemberId()) != null) {
	        throw new IllegalArgumentException("Member ID already exists");
	    }

	    members.add(member);

	}
	
	// Remove an existing member
	public void removeMember(String memberId) {
	    Member member = searchMember(memberId);

	    if (member == null) {
	        throw new IllegalArgumentException("Member not found");
	    }

	    if (countActiveLoans(memberId) > 0) {
	        throw new IllegalStateException(
	                "Cannot remove member with active loans");
	    }

	    if (hasMemberLoans(memberId)) {
	        throw new IllegalStateException(
	                "Cannot remove member with loan history");
	    }

	    members.remove(member);

	}
	
	// Search for a loan by its ID
	public Loan searchLoan(String loanId) {
		for (Loan loan : loans) {
			if (loan.getLoanID().equalsIgnoreCase(loanId)) {
				return loan;
			}
		}
		return null;
	}
	
	// Count a member's active loans
	public int countActiveLoans(String memberId) {
		int count = 0;
		
		for (Loan loan : loans) {
			if (loan.getMemberID().equalsIgnoreCase(memberId) && !loan.isReturned()) {
				count++;
			}
		}
		return count;
	}
	
	// Check whether a book has any loan records
	public boolean hasBookLoans(String bookId) {
		for (Loan loan : loans) {
			if (loan.getBook().getBookID().equalsIgnoreCase(bookId)) {
				return true;
			}
		}
		
		return false;
	}
	
	// Check whether a member has any loan records
	public boolean hasMemberLoans(String memberId) {
		for (Loan loan : loans) {
			if (loan.getMemberID().equalsIgnoreCase(memberId)) {
				return true;
			}
		}
		
		return false;
	}
	
	// Check whether a member already borrowed the book
	public boolean hasActiveBookLoan(String bookId, String memberId) {
		for (Loan loan : loans) {
			if (loan.getBook().getBookID().equalsIgnoreCase(bookId) && loan.getMemberID().equalsIgnoreCase(memberId) && !loan.isReturned()) {
				return true;
			}
		}
		return false;
	}
	
	// Borrow a book
	public void borrowBook(String loanId, String bookId, String memberId) {

	    Member member = searchMember(memberId);
	    Book book = searchBook(bookId);

	    if (member == null) {
	        throw new IllegalArgumentException("Member not found");
	    }

	    if (book == null) {
	        throw new IllegalArgumentException("Book not found");
	    }

	    if (searchLoan(loanId) != null) {
	        throw new IllegalArgumentException("Loan ID already exists");
	    }

	    if (hasActiveBookLoan(bookId, memberId)) {
	        throw new IllegalStateException("Member has already borrowed this book");
	    }

	    if (countActiveLoans(memberId) >= member.getBorrowingLimit()) {
	        throw new IllegalStateException("Borrowing limit reached");
	    }

	    if (!book.isAvailable()) {
	        throw new IllegalStateException("Book is unavailable");
	    }

	    LocalDate borrowDate = LocalDate.now();

	    int loanDays = member.getLoanDuration();

	    Loan loan = new Loan(loanId, book, member, borrowDate, loanDays);

	    member.borrowBook(book);

	    loans.add(loan);

	}

	// Return a borrowed book
	public void returnBook(String loanId) {

	    Loan loan = searchLoan(loanId);

	    if (loan == null) {
	        throw new IllegalArgumentException("Loan not found");
	    }

	    if (loan.isReturned()) {
	        throw new IllegalStateException("Book already returned");
	    }

	    Book book = loan.getBook();

	    Member member = searchMember(loan.getMemberID());

	    if (member == null) {
	        throw new IllegalStateException("Member not found");
	    }

	    member.returnBook(book);

	    loan.returnLoan(LocalDate.now());

	}
}
