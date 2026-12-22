package library;

import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class FileHandling {

	private static final String Data_Folder = "data";
	private static final String Book_File = "data/books.txt";
	private static final String Member_File = "data/members.txt";
	private static final String Loan_File = "data/loans.txt";
	
	// Initialise data folder and files
	public void initialiseFiles() {
		
		try {
			
			// Create data folder
			File folder = new File(Data_Folder);
			
			if (!folder.exists()) {
				folder.mkdir();
			}
			
			// Create text files
			File bookFile = new File(Book_File);
			File memberFile = new File(Member_File);
			File loanFile = new File(Loan_File);
			
			bookFile.createNewFile();
			memberFile.createNewFile();
			loanFile.createNewFile();
			
		} catch (IOException e) {
			System.out.println("Error creating data files.");
		}
	}
	
	// Save all book records into text file
	public void saveBooks(ArrayList<Book> books) {
		try (PrintWriter writer = new PrintWriter(new FileWriter(Book_File))) {
			for (Book book : books) {
				writer.println(book.getBookID() + "|" + book.getTitle() + "|" + book.getAuthor() + "|" + book.getGenre() + "|" + book.getPublisher() + "|" + book.getPublicationDate() + "|" + book.getPrice() + "|" + book.getStockQuantity() + "|" + book.getBorrowed_books()); 
			}
			
		} catch (IOException e) {
			System.out.println("Error saving book records");
		}
	}
}
