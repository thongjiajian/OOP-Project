package library;

import java.time.LocalDate;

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
    private int borrowedCount;

    // Main Constructor
    public Book(String bookId, String title, String author, String genre, String publisher, LocalDate publicationDate,
            double price, int stockQuantity, int borrowedCount) {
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
        setBorrowedCount(borrowedCount);
    }

    // Setters / Getters
    public String getBookId() {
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
    public void setPrice(double price) {
        if (price < 0)
            throw new IllegalArgumentException("Price cant be negative");
        this.price = price;
    }
    public int getStockQuantity() {
        return stockQuantity;
    }
    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0)
            throw new IllegalArgumentException("Stock Quantity cannot be negative");
        else if (stockQuantity < borrowedCount) {
            throw new IllegalArgumentException("Stock Quantity cannot be less than borrowed books");
        }
        this.stockQuantity = stockQuantity;
    }
    public int getBorrowedCount() {
        return borrowedCount;
    }
    public void setBorrowedCount(int borrowedCount) {
        if (borrowedCount < 0)
            throw new IllegalArgumentException("Borrowed Books cannot be negative");
        else if (borrowedCount > stockQuantity) {
            throw new IllegalArgumentException("Borrowed Books cannot be more than Stock Quantity");
        }
        this.borrowedCount = borrowedCount;
    }

    // Other Function
    public boolean isAvailable() {
        return (getStockQuantity() - getBorrowedCount()) > 0;
    }

    public void borrowBook() {
        if (!isAvailable()) {
            throw new IllegalStateException("No more books to borrow");
        }
        setBorrowedCount(getBorrowedCount() + 1);
    }

	public void returnBook() {
		if (getBorrowedCount() <= 0) {
			throw new IllegalStateException("No books are borrowed"); //used when an operation is inappropriate for an object's current state
		}
        setBorrowedCount(getBorrowedCount() - 1);
	}

    @Override
    public String toString() {
        return String.format("Book ID: %s\nTitle: %s\nAuthor: %s\nGenre: %s\nPublisher: %s\nPublicationDate: %s\nPrice: %.2f\nStock Quantity: %d\nBorrowed Books: %d\n", 
        bookId, getTitle(), getAuthor(), getGenre(), getPublisher(), getPublicationDate(), getPrice(), getStockQuantity(), getBorrowedCount());
    }

    // public static void main(String[] args) {
    //     Book b1 = new Book("123", "Hello", "James", "Fiction", "Universal", LocalDate.of(2026, 6, 7), 30, 2, 0);
    //     System.out.printf("%s\n", b1);
    // }
}
