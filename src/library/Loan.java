package library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Loan {
    private double fine;
    private LocalDate dueDate;
    private LocalDate borrowDate;
    private String loanID;
    private Book book;
    private LocalDate returnDate;
    private String memberID;
    public int loanDays;
    private final Member member;

    public Loan(String l, Book b, Member m, LocalDate bd, int ld) {
    	if (l == null || l.trim().isEmpty()) {
    		throw new IllegalArgumentException("Invalid loan ID.");
    	}
    	
    	if (b == null || m == null || bd == null || ld <= 0) {
    		throw new IllegalArgumentException("Invalid loan details");
    	}
    	
    	loanID = l;
    	book = b;
    	member = m;
    	memberID = m.getMemberId();
    	borrowDate = bd;
    	loanDays = ld;
    	dueDate = bd.plusDays(ld);
    	returnDate = null;
    	fine = 0.0;
    }

    public String getMemberID() {
        return memberID;
    }
    public String getLoanID() {
        return loanID;
    }
    public LocalDate getBorrowDate() {
        return borrowDate;
    }
    public LocalDate getReturnDate() {
        return returnDate;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public int getLoanDays() {
        return loanDays;
    }
    public double getFine() {
        return fine;
    }
    public Book getBook() {
    	return book;
    }

    public boolean isReturned() {
        return returnDate != null;
    }// This is use to dertermine the book is returned or not.

    public long getOverdueDays(LocalDate currentDate) {
        if (currentDate == null) {
            throw new IllegalArgumentException("Current date cannot be null !");

        }//use to caculate the overdue days

        LocalDate realReturnDate = isReturned() ? returnDate : currentDate;//use the real date to calculate if the book is alredy return, if not, use the current date to caclulate the overdue days.

        if (!realReturnDate.isAfter(dueDate)) {
            return 0;  
        }

        return ChronoUnit.DAYS.between(dueDate, realReturnDate);//caclulate the diffence of the days
    
    }

    public double calculateFine(LocalDate currentDate) {
        long overdueDays = getOverdueDays(currentDate);
        return member.calculateFine(overdueDays);
    }// use to calculate the fine based on the overdue days

    public boolean isOverdue(LocalDate currentDate) {
        return getOverdueDays(currentDate) > 0;
    }

    public void returnLoan(LocalDate returnDate) {
        if (returnDate == null) {
            throw new IllegalArgumentException("Return date cannot be null !");
        }
        
        if (isReturned()) {
            throw new IllegalStateException("This book has already been returned.");
        }//the book is returned
        
        if (returnDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException("Return date cannot be before borrow date.");
        }//the return date must be after the borrow date

        this.returnDate = returnDate;
        
        this.fine = calculateFine(returnDate);
    }

    // Restore saved return date and fine
    void restoreReturnDetails(LocalDate savedReturnDate, double savedFine) {
    	if (savedReturnDate == null || savedReturnDate.isBefore(borrowDate)) {
    		throw new IllegalArgumentException("Invalid saved return date.");
    	}
    	
    	if (!Double.isFinite(savedFine) || savedFine < 0) {
    		throw new IllegalArgumentException("Invalid saved fine.");
    	}
    	returnDate = savedReturnDate;
    	fine = savedFine;
    }

 // Process book borrowing
    public static void borrowBook(InputHelper inputHelper,
            Librarian librarian, Library library,
            FileHandling fileHandling) {

        System.out.println("\nBorrow Book\n");

        String loanId = inputHelper.readText("Enter Loan ID: ");
        String bookId = inputHelper.readText("Enter Book ID: ");
        String memberId = inputHelper.readText("Enter Member ID: ");

        try {
            librarian.borrowBook(loanId, bookId, memberId);

            fileHandling.saveLoans(library.getLoans());
            fileHandling.saveBooks(library.getBooks());

            System.out.println("\nBook borrowed successfully!");
            System.out.println(library.searchLoan(loanId));

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
 // Process book returning
    public static void returnBook(InputHelper inputHelper,
            Librarian librarian, Library library,
            FileHandling fileHandling) {

        System.out.println("\nReturn Book\n");

        String loanId = inputHelper.readText("Enter Loan ID: ");

        try {
            librarian.returnBook(loanId);

            fileHandling.saveLoans(library.getLoans());
            fileHandling.saveBooks(library.getBooks());

            System.out.println("\nBook returned successfully!");
            System.out.println(library.searchLoan(loanId));

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
 // Search for an existing loan
    public static void searchLoan(InputHelper inputHelper,
            Library library) {

        System.out.println("\nSearch Loan\n");

        String loanId = inputHelper.readText("Enter Loan ID: ");

        Loan loan = library.searchLoan(loanId);

        if (loan == null) {
            System.out.println("Loan not found!");
        } else {
            System.out.println(loan);
        }
    }
    
 // Display all loan records
    public static void viewAllLoans(Library library) {

        System.out.println("\nView All Loans\n");

        ArrayList<Loan> loans = library.getLoans();

        if (loans.isEmpty()) {
            System.out.println("No loan records found.");
        } else {
            System.out.println("Total loans: " + loans.size());

            for (Loan loan : loans) {
                System.out.println(loan);
            }
        }
    }
    
    public String getStatus() {
        if (isReturned()) {
            return "Returned";
        }

        if (isOverdue(LocalDate.now())) {
            return "Overdue";
        }

        return "Borrowed";
    }
    
    @Override
    public String toString() {
        return String.format(
            "========================================\n" +
            "              LOAN DETAILS\n" +
            "========================================\n" +
            "%-18s: %s\n" +
            "%-18s: %s\n" +
            "%-18s: %s\n" +
            "%-18s: %s\n" +
            "%-18s: %s\n" +
            "%-18s: %s\n" +
            "%-18s: %s\n" +
            "%-18s: %s\n" +
            "%-18s: RM %.2f\n" +
            "========================================\n",
            "Loan ID", loanID,
            "Book ID", book.getBookID(),
            "Book Title", book.getTitle(),
            "Member ID", memberID,
            "Borrow Date", borrowDate,
            "Due Date", dueDate,
            "Return Date", returnDate == null ? "-" : returnDate,
            "Status", getStatus(),
            isReturned() ? "Fine" : "Estimated Fine",
            isReturned() ? fine : calculateFine(LocalDate.now())
        );
    }
}