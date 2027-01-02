package library;

import java.util.ArrayList;
import java.util.List;

public abstract class Member {
    //Attributes
	private final String memberId;
	private String memberName;
	private String memberEmail;
	private final List<Book> borrowedBooks;
	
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
	    return new ArrayList<>(borrowedBooks);
	}
	
	//Setters
	public void setMemberName(String memberName) {
	    if (!isValidName(memberName)) {
	        throw new IllegalArgumentException("Invalid member name");
	    }

	    this.memberName = memberName;
	}
	
	public void setMemberEmail(String memberEmail) {
	    if (!isValidEmail(memberEmail)) {
	        throw new IllegalArgumentException("Invalid email address");
	    }

	    this.memberEmail = memberEmail;
	}
	
	// Validate member name
	public static boolean isValidName(String name) {
	    return name != null &&
	           name.matches("[\\p{L}\\p{M} .'/\\-]+") &&
	           name.matches(".*\\p{L}.*");
	}
	
	// Validate member email
	public static boolean isValidEmail(String email) {
	    return email != null && email.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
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
	
	void restoreBorrowedBook(Book book) {
	    if (book == null) {
	        throw new IllegalArgumentException("Invalid book");
	    }

	    if (borrowedBooks.contains(book)) {
	        throw new IllegalStateException(
	                "Member has already borrowed this book");
	    }

	    if (borrowedBooks.size() >= getBorrowingLimit()) {
	        throw new IllegalStateException("Borrowing limit reached");
	    }

	    borrowedBooks.add(book);
	}

	// Register a new student member
	public static void registerStudent(InputHelper inputHelper,
	        Librarian librarian, Library library,
	        FileHandling fileHandling) {

	    System.out.println("\nRegister Student Member\n");

	    String memberId = inputHelper.readText("Enter Member ID: ");
	    String memberName = inputHelper.readName("Enter Member Name: ");
	    String memberEmail = inputHelper.readEmail("Enter Member Email: ");

	    try {
	        librarian.registerStudent(memberId, memberName, memberEmail);

	        fileHandling.saveMembers(library.getMembers());

	        System.out.println("\nStudent member registered successfully!");
	        System.out.println(library.searchMember(memberId));

	    } catch (IllegalArgumentException | IllegalStateException e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	// Register a new staff member
	public static void registerStaff(InputHelper inputHelper,
	        Librarian librarian, Library library,
	        FileHandling fileHandling) {

	    System.out.println("\nRegister Staff Member\n");

	    String memberId = inputHelper.readText("Enter Member ID: ");
	    String memberName = inputHelper.readName("Enter Member Name: ");
	    String memberEmail = inputHelper.readEmail("Enter Member Email: ");

	    try {
	        librarian.registerStaff(memberId, memberName, memberEmail);

	        fileHandling.saveMembers(library.getMembers());

	        System.out.println("\nStaff member registered successfully!");
	        System.out.println(library.searchMember(memberId));

	    } catch (IllegalArgumentException | IllegalStateException e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	// Search members by ID or name
	public static void searchMember(InputHelper inputHelper,
	        Library library) {

	    System.out.println("\nSearch Member\n");

	    String keyword = inputHelper.readText(
	            "Enter Member ID or Name: ");

	    ArrayList<Member> results = library.searchMembers(keyword);

	    if (results.isEmpty()) {
	        System.out.println("No matching members found.");
	    } else {
	        System.out.println("\nMatching members found: " + results.size());

	        for (Member member : results) {
	            System.out.println(member);
	        }
	    }
	}
	
	// Remove an existing member
	public static void removeMember(InputHelper inputHelper,
	        Librarian librarian, Library library,
	        FileHandling fileHandling) {

	    System.out.println("\nRemove Member\n");

	    String memberId = inputHelper.readText("Enter Member ID: ");

	    Member member = library.searchMember(memberId);

	    if (member == null) {
	        System.out.println("Member not found.");
	        return;
	    }

	    System.out.println(member);

	    if (!inputHelper.confirmAction(
	            "Are you sure you want to remove this member?")) {

	        System.out.println("Member removal cancelled.");
	        return;
	    }

	    try {
	        librarian.removeMember(memberId);

	        fileHandling.saveMembers(library.getMembers());

	        System.out.println("\nMember removed successfully!");

	    } catch (IllegalArgumentException | IllegalStateException e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	// Display all registered members
	public static void viewAllMembers(Library library) {

	    System.out.println("\nView All Members\n");

	    ArrayList<Member> members = library.getMembers();

	    if (members.isEmpty()) {
	        System.out.println("No registered members.");
	    } else {
	        System.out.println("Total members: " + members.size());

	        for (Member member : members) {
	            System.out.println(member);
	        }
	    }
	}
	
	//Method Overriding
	@Override
	public String toString() {
	    return String.format(
	        "========================================\n" +
	        "             MEMBER DETAILS\n" +
	        "========================================\n" +
	        "%-18s: %s\n" +
	        "%-18s: %s\n" +
	        "%-18s: %s\n" +
	        "%-18s: %s\n" +
	        "%-18s: %d\n" +
	        "========================================\n",
	        "Member ID", getMemberId(),
	        "Member Name", getMemberName(),
	        "Member Email", getMemberEmail(),
	        "Member Type", getMemberType(),
	        "Borrowed Books", getBorrowedBooks().size()
	    );
	}
}
