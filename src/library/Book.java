package library;

import java.time.LocalDate;
import java.util.ArrayList;

public class Book {
    // Attributes
    // Identifiers
    private final String bookId;
    private String title;
    // Core Descriptive Info
    private String author;
    private String genre;
    // Publication Details
    private String publisher;
    private LocalDate publicationDate;
    // Pricing Info
    private double price;
    // Status
    private int stockQuantity;
    private int borrowed_books;

    // Main Constructor
    public Book(String bookId, String title, String author, String genre, String publisher, LocalDate publicationDate,
            double price, int stockQuantity, int borrowed_books) {
        if (bookId == null || bookId.isBlank())
			throw new IllegalArgumentException("Book ID cannot be empty");
        this.bookId = bookId;
        setTitle(title);
        setAuthor(author);
        setGenre(genre);
        setPublisher(publisher);
        setPublicationDate(publicationDate);
        setPrice(price);
        setStockQuantity(stockQuantity);
        setBorrowed_books(borrowed_books);
    }

    // Setters / Getters
    public String getBookID() {
		return bookId;
	}
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        if (title == null || title.isBlank())
			throw new IllegalArgumentException("Title cannot be empty");
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        if (author == null || author.isBlank())
            throw new IllegalArgumentException("Author cannot be empty");
        this.author = author;
    }
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        if (genre == null || genre.isBlank())
            throw new IllegalArgumentException("Genre cannot be empty");
        this.genre = genre;
    }
    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher) {
        if (publisher == null || publisher.isBlank())
            throw new IllegalArgumentException("Publisher cannot be empty");
        this.publisher = publisher;
    }
    public LocalDate getPublicationDate() {
        return publicationDate;
    }
    public void setPublicationDate(LocalDate publicationDate) {
        if (publicationDate == null)
            throw new IllegalArgumentException("Publication Date cannot be empty");
        this.publicationDate = publicationDate;
    }
    public double getPrice() {
        return price;
    }
    
    public static boolean isValidPrice(double price) {
        return Double.isFinite(price) && price >= 0;
    }
    
    public void setPrice(double price) {
        if (!isValidPrice(price)) {
            throw new IllegalArgumentException(
                    "Price must be a valid non-negative number");
        }

        this.price = price;
    }
    
    public int getStockQuantity() {
        return stockQuantity;
    }
    
    public static void validateStockQuantity(
            int stockQuantity, int borrowedBooks) {

        if (stockQuantity < 0) {
            throw new IllegalArgumentException(
                    "Stock quantity cannot be negative");
        }

        if (stockQuantity < borrowedBooks) {
            throw new IllegalArgumentException(
                    "Stock quantity cannot be less than borrowed books");
        }
    }
    
    public void setStockQuantity(int stockQuantity) {
        validateStockQuantity(stockQuantity, borrowed_books);

        this.stockQuantity = stockQuantity;
    }
    
    public int getBorrowed_books() {
        return borrowed_books;
    }
    
    private void setBorrowed_books(int borrowed_books) {
        if (borrowed_books < 0)
            throw new IllegalArgumentException("Borrowed Books cannot be negative");
        else if (borrowed_books > stockQuantity) {
            throw new IllegalArgumentException("Borrowed Books cannot be more than Stock Quantity");
        }
    
        this.borrowed_books = borrowed_books;
    }

    public int getAvailableQuantity() {
        return stockQuantity - borrowed_books;
    }
    
    // Other Function
    public boolean isAvailable() {
        return getAvailableQuantity() > 0;
    }
    
    // Update existing book attributes
    public void updateDetails(String title, String author,
            String genre, String publisher,
            LocalDate publicationDate, double price,
            int stockQuantity) {

        // Validate all new information first
        Book updatedBook = new Book(bookId, title, author,
                genre, publisher, publicationDate,
                price, stockQuantity, borrowed_books);

        // Update the existing book
        this.title = updatedBook.getTitle();
        this.author = updatedBook.getAuthor();
        this.genre = updatedBook.getGenre();
        this.publisher = updatedBook.getPublisher();
        this.publicationDate = updatedBook.getPublicationDate();
        this.price = updatedBook.getPrice();
        this.stockQuantity = updatedBook.getStockQuantity();
    }

    public void borrowBook() {
        if (!isAvailable()) {
            throw new IllegalStateException("No more books to borrow");
        }
        setBorrowed_books(getBorrowed_books() + 1);
    }

	public void returnBook() {
		if (getBorrowed_books() <= 0) {
			throw new IllegalStateException("No books are borrowed"); //used when an operation is inappropriate for an object's current state
		}
        setBorrowed_books(getBorrowed_books() - 1);
	}

	// Receive book details and add a new book
	public static void addBook(InputHelper inputHelper,
	        Librarian librarian, Library library,
	        FileHandling fileHandling) {

	    System.out.println("\nAdd Book\n");

	    String bookId = inputHelper.readText("Enter Book ID: ");
	    String title = inputHelper.readText("Enter Title: ");
	    String author = inputHelper.readText("Enter Author: ");
	    String genre = inputHelper.readText("Enter Genre: ");
	    String publisher = inputHelper.readText("Enter Publisher: ");

	    LocalDate publicationDate = inputHelper.readDate(
	            "Enter Publication Date (YYYY-MM-DD): ");

	    double price = inputHelper.readDouble("Enter Price (RM): ");
	    int stockQuantity = inputHelper.readStockQuantity(
	            "Enter Stock Quantity: ");

	    try {
	        librarian.addBook(bookId, title, author, genre,
	                publisher, publicationDate, price, stockQuantity);

	        fileHandling.saveBooks(library.getBooks());

	        System.out.println("\nBook added successfully!");
	        System.out.println(library.searchBook(bookId));

	    } catch (IllegalArgumentException | IllegalStateException e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	// Search books by ID or title
	public static void searchBook(InputHelper inputHelper, Library library) {

	    System.out.println("\nSearch Book\n");

	    String keyword = inputHelper.readText("Enter Book ID or Title: ");

	    ArrayList<Book> results = library.searchBooks(keyword);

	    if (results.isEmpty()) {
	        System.out.println("No matching books found.");
	    } else {
	        System.out.println("\nMatching books found: " + results.size());

	        for (Book book : results) {
	            System.out.println(book);
	        }
	    }
	}
	
	// Update existing book information
	public static void updateBook(InputHelper inputHelper,
	        Librarian librarian, Library library,
	        FileHandling fileHandling) {

	    System.out.println("\nUpdate Book\n");

	    String bookId = inputHelper.readText("Enter Book ID: ");

	    Book book = library.searchBook(bookId);

	    if (book == null) {
	        System.out.println("Book not found.");
	        return;
	    }

	    System.out.println("\nCurrent Book Details:");
	    System.out.println(book);

	    System.out.println("Press Enter to keep the current value.\n");

	    String title = inputHelper.readOptionalText(
	            "Enter New Title", book.getTitle());

	    String author = inputHelper.readOptionalText(
	            "Enter New Author", book.getAuthor());

	    String genre = inputHelper.readOptionalText(
	            "Enter New Genre", book.getGenre());

	    String publisher = inputHelper.readOptionalText(
	            "Enter New Publisher", book.getPublisher());

	    LocalDate publicationDate = inputHelper.readOptionalDate(
	            "Enter New Publication Date", book.getPublicationDate());

	    double price = inputHelper.readOptionalDouble(
	            "Enter New Price (RM)", book.getPrice());

	    int stockQuantity = inputHelper.readOptionalStock(
	            "Enter New Stock Quantity", book.getStockQuantity(),
	            book.getBorrowed_books());

	    try {
	        librarian.updateBook(bookId, title, author, genre,
	                publisher, publicationDate, price, stockQuantity);

	        fileHandling.saveBooks(library.getBooks());

	        System.out.println("\nBook updated successfully!");
	        System.out.println("\nUpdated Book Details:");
	        System.out.println(library.searchBook(bookId));

	    } catch (IllegalArgumentException | IllegalStateException e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	// Remove an existing book
	public static void removeBook(InputHelper inputHelper,
	        Librarian librarian, Library library,
	        FileHandling fileHandling) {

	    System.out.println("\nRemove Book\n");

	    String bookId = inputHelper.readText("Enter Book ID: ");

	    Book book = library.searchBook(bookId);

	    if (book == null) {
	        System.out.println("Book not found.");
	        return;
	    }

	    System.out.println(book);

	    if (!inputHelper.confirmAction(
	            "Are you sure you want to remove this book?")) {

	        System.out.println("Book removal cancelled.");
	        return;
	    }

	    try {
	        librarian.removeBook(bookId);

	        fileHandling.saveBooks(library.getBooks());

	        System.out.println("\nBook removed successfully!");

	    } catch (IllegalArgumentException | IllegalStateException e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	// Display all book records
	public static void viewAllBooks(Library library) {
	    System.out.println("\nView All Books\n");

	    ArrayList<Book> books = library.getBooks();

	    if (books.isEmpty()) {
	        System.out.println("No books available.");
	    } else {
	        System.out.println("Total books: " + books.size());

	        for (Book book : books) {
	            System.out.println(book);
	        }
	    }
	}
	
	@Override
	public String toString() {
	    return String.format(
	        "========================================\n" +
	        "              BOOK DETAILS\n" +
	        "========================================\n" +
	        "%-18s: %s\n" +
	        "%-18s: %s\n" +
	        "%-18s: %s\n" +
	        "%-18s: %s\n" +
	        "%-18s: %s\n" +
	        "%-18s: %s\n" +
	        "%-18s: RM %.2f\n" +
	        "%-18s: %d\n" +
	        "%-18s: %d\n" +
	        "%-18s: %d\n" +
	        "========================================\n",
	        "Book ID", getBookID(),
	        "Title", getTitle(),
	        "Author", getAuthor(),
	        "Genre", getGenre(),
	        "Publisher", getPublisher(),
	        "Publication Date", getPublicationDate(),
	        "Price", getPrice(),
	        "Stock Quantity", getStockQuantity(),
	        "Borrowed Books", getBorrowed_books(),
	        "Available Books", getAvailableQuantity()
	    );
	}
}
