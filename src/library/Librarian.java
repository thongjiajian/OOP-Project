package library;

import java.time.LocalDate;

public class Librarian {

    // Attribute
    private final Library library;

    // Constructor
    public Librarian(Library library) {
        if (library == null) {
            throw new IllegalArgumentException("Library cannot be null");
        }
        this.library = library;
    }


 // Add new book into library
    public void addBook(String bookId, String title,
                     String author, String genre,
                     String publisher, LocalDate publicationDate,
                     double price, int stockQuantity) {

    	Book book = new Book(bookId, title, author,
                          	genre, publisher, publicationDate,
                          	price, stockQuantity, 0);

    	library.addBook(book);
 }


    // Remove book by using book ID
    public void removeBook(String bookId) {
        if (bookId == null || bookId.isBlank()) {
            throw new IllegalArgumentException("Book ID cannot be empty");
        }

        library.removeBook(bookId);
    }

 // Update book information
    public void updateBook(String bookId, String title, String author,
            String genre, String publisher, LocalDate publicationDate,
            double price, int stockQuantity) {

        library.updateBook(bookId, title, author, genre,
                publisher, publicationDate, price, stockQuantity);
    }

    // Register new student member
    public void registerStudent(String memberId, String memberName, String memberEmail) {
        StudentMember student = new StudentMember(memberId, memberName, memberEmail);

        library.registerMember(student);
    }

    // Register new staff member
    public void registerStaff(String memberId, String memberName, String memberEmail) {
        StaffMember staff = new StaffMember(memberId, memberName, memberEmail);

        library.registerMember(staff);
    }
    
    // Remove an existing member
    public void removeMember(String memberId) {
    	library.removeMember(memberId);
    }
    
    // Process book borrowing
    public void borrowBook(String loanId, String bookId, String memberId) {
    	library.borrowBook(loanId, bookId, memberId);
    }
    
    // Process book returning
    public void returnBook(String loanId) {
    	library.returnBook(loanId);
    }
}
