package library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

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

    @Override
    public String toString() {
        String status;
        
        if (isReturned()) {
            status = "Returned on " + returnDate;
        } 
        else {
            status = "Not returned yet [Due: " + dueDate + "]";
        }

        return "Loan ID: " + loanID
                + "\nBook ID: " + book.getBookID()
                + "\nBook Title: " + book.getTitle()
                + "\nMember ID: " + memberID
                + "\nBorrow Date: " + borrowDate
                + "\nDue Date: " + dueDate
                + "\nStatus: " + status
                + "\nFine: RM " + fine;
    }

}
