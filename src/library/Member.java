package library;

import java.util.ArrayList;
import java.util.List;

public abstract class Member {
    //Attributes
	private final String memberId;
	private String memberName;
	private String memberEmail;
	private List<Book> borrowedBooks;
	
	//Constructor
	public Member(String memberId, String memberName, String memberEmail) {
		if (memberId == null || memberId.isBlank()) {
			throw new IllegalArgumentException("Member ID cannot be empty");
		}
		this.memberId = memberId;
		setMemberName(memberName);
		setMemberEmail(memberEmail);
		this.borrowedBooks = new ArrayList<>();	
	}
	
	//Getters
	public String getMemberId() {
		return memberId;
	}
	
	public String getMemberName() {
		return memberName;
	}
	
	public String getMemberEmail() {
		return memberEmail;
	}
	public List<Book> getBorrowedBooks() {
    	return borrowedBooks;
	}
	
	//Setters
	public void setMemberName(String memberName) {
		if (memberName == null || memberName.isBlank()) {
			throw new IllegalArgumentException("Member name cannot be empty");
		}
		this.memberName = memberName;
	}
	
	public void setMemberEmail(String memberEmail) {
		if (memberEmail == null || memberEmail.isBlank() || !memberEmail.contains("@")) {
			throw new IllegalArgumentException("Invalid email address");
		}
		this.memberEmail = memberEmail;
	}
	
	//Abstract methods
	public abstract int getBorrowingLimit();
	public abstract int getLoanDuration();
	public abstract double calculateFine(long overdueDays);
	public abstract String getMemberType();

	// Other functions
	// A member borrows a book 
	public void borrowBook(Book book) {
		if (book == null) {
			throw new IllegalArgumentException("Book cannot be null");
		}
		// Automatically checks the subclass's BORROWING_LIMIT (e.g., 3 for StudentMember)
		if (borrowedBooks.size() >= getBorrowingLimit()) {
			throw new IllegalStateException(getMemberType() + " borrowing limit of " + getBorrowingLimit() + " reached.");
		}
		if (!book.isAvailable()) {
			throw new IllegalStateException("No available copies of: " + book.getTitle());
		}
		// Optional: prevent the same member from borrowing the exact same book twice
		if (borrowedBooks.contains(book)) {
			throw new IllegalStateException("Member already borrowed this book");
		}

		book.borrowBook();          // 1. Updates the count inside Book
		borrowedBooks.add(book);   // 2. Adds the Book object to Member's ArrayList
	}

	public void returnBook(Book book) {
		if (book == null || !borrowedBooks.contains(book)) {
			throw new IllegalArgumentException("This member did not borrow that book");
		}

		book.returnBook();            // 1. Decrements the count inside Book
		borrowedBooks.remove(book);  // 2. Removes the Book object from Member's ArrayList
	}

	//Method Overriding
	@Override
	public String toString() {
		return String.format("Member Id: %s\nMember Name: %s\nMember Email: %s\n Member Type: %s\nBorrowed Books: %d\n", getMemberId(), getMemberName(), getMemberEmail(), getMemberType(), getBorrowedBooks().size());	
	}
}
