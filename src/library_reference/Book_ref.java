package library_reference;

public class Book_ref {

	//Attributes
	private final String BookID; //bookid will nvr change
	private String title; //stores book title
	private String author; //stores author name
	private String category; //group by subject
	private boolean available; //determines whether a book can be borrowed or no
	
	//constructor
	public Book_ref(String BookID, String title, String author, String category) {
		if (BookID == null || BookID.isBlank()) {
			throw new IllegalArgumentException("Book ID cannot be empty"); //avoid invalid information provided
		}
		this.BookID = BookID;
		setTitle(title);
		setAuthor(author);
		setCategory(category);
		this.available = true;
	}

	//Getter
	public String getBookID() {
		return BookID;
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public String getCategory() {
		return category;
	}

	public boolean isAvailable() { //Java use "is" for boolean getters
		return available;
	}

	//Setter
	//no setter for bookid bcs it should remain unchanged
	public void setTitle(String title) { 
		if (title == null || title.isBlank()) {
			throw new IllegalArgumentException("Title cannot be empty");
		}
		this.title = title;
	}

	public void setAuthor(String author) {
		if (author == null || author.isBlank()) {
			throw new IllegalArgumentException("Author cannot be empty");
		}
		this.author = author;
	}

	public void setCategory(String category) {
		if (category == null || category.isBlank()) {
			throw new IllegalArgumentException("Category cannot be empty");
		}
		this.category = category;
	}
	
	//borrowing method
	public void borrowBook() {
		if (!available) { //!available means false
			throw new IllegalStateException("Book is already borrowed by someone"); //Rejects an invalid borrowing operation
		}
		available = false;
	}
	
	//returning method
	public void returnBook() {
		if (available) {
			throw new IllegalStateException("Book is not currently borrowed"); //used when an operation is inappropriate for an object's current state
		}
		available = true;
	}
	
	//Method Overriding
	@Override
	public String toString() {
		return "Book ID: " + BookID + "\nTitle: " + title + "\nAuthor: " + author + "\nCategory: " + category + "\nStatus: " + (available ? "Available" : "Borrowed"); //last one call ternary operator (condition ? valueIfTrue : valueIfFalse)
	}
}