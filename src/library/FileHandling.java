package library;

import java.io.*;
import java.util.ArrayList;
import java.time.LocalDate;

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
			throw new IllegalStateException("Error creating data files.");
		}
	}
	
	// Save all book records into text file
	public void saveBooks(ArrayList<Book> books) {
		try (PrintWriter writer = new PrintWriter(new FileWriter(Book_File))) {
			for (Book book : books) {
				writer.println(book.getBookID() + "|" + book.getTitle() + "|" + book.getAuthor() + "|" + book.getGenre() + "|" + book.getPublisher() + "|" + book.getPublicationDate() + "|" + book.getPrice() + "|" + book.getStockQuantity() + "|" + book.getBorrowed_books()); 
			}
			
			if (writer.checkError()) {
			    throw new IOException("Unable to write records to file.");
			}
			
		} catch (IOException e) {
			throw new IllegalStateException("Error saving book records", e);
		}
	}
	
	// Load book records from text file
	public void loadBooks(Library library) {
		try (BufferedReader reader = new BufferedReader(new FileReader(Book_File))) {
			String line;
			
			while ((line = reader.readLine()) != null) {
				String[] data = line.split("\\|", -1);
				
				if (data.length != 9) {
					throw new IllegalArgumentException("Invalid book record: " + line);
					
				}
				Book book = new Book(data[0], data[1], data[2], data[3], data[4], LocalDate.parse(data[5]), Double.parseDouble(data[6]), Integer.parseInt(data[7]), Integer.parseInt(data[8]));
				
				library.restoreBook(book);
			}
			
		} catch (IOException e) {
			throw new IllegalStateException("Error loading book records.");
		}
	}
	
	// Save all member records into text file
	public void saveMembers(ArrayList<Member> members) {
		try (PrintWriter writer = new PrintWriter(new FileWriter(Member_File))) {
			for (Member member : members) {
				writer.println(member.getMemberId() + "|" + member.getMemberName() + "|" + member.getMemberEmail() + "|" + member.getMemberType());
			}
			
			if (writer.checkError()) {
			    throw new IOException("Unable to write records to file.");
			}
			
		} catch (IOException e) {
			throw new IllegalStateException("Error saving member records.", e);
		}
	}
	
	// Load member records from text file
	public void loadMembers(Library library) {
		try (BufferedReader reader = new BufferedReader(new FileReader(Member_File))) {
			String line;
			
			while ((line = reader.readLine()) != null) {
				String[] data = line.split("\\|", -1);
				
				if (data.length != 4) {
					throw new IllegalArgumentException("Invalid member record: " + line);
				}
				
				Member member;
				
				if (data[3].equals("Student")) {
					member = new StudentMember(data[0], data[1], data[2]);
				} else if (data[3].equals("Staff")) {
					member = new StaffMember(data[0], data[1], data[2]);
				} else {
					throw new IllegalArgumentException("Invalid member type: " + data[3]);
				}
				
				library.restoreMember(member);
			}
		} catch (IOException e) {
			throw new IllegalStateException("Error loading member records.");
		}
	}
	
	// Save all loan records into text file
	public void saveLoans(ArrayList<Loan> loans) {
		try (PrintWriter writer = new PrintWriter (new FileWriter(Loan_File))) {
			for (Loan loan : loans) {
				writer.println(loan.getLoanID() + "|" + loan.getBook().getBookID() + "|" + loan.getMemberID() + "|" + loan.getBorrowDate() + "|" + loan.getLoanDays() + "|" + loan.getReturnDate() + "|" + loan.getFine());
			}
			
			if (writer.checkError()) {
			    throw new IOException("Unable to write records to file.");
			}
			
		} catch (IOException e) {
			throw new IllegalStateException("Error saving loan records.", e);
		}
	}
	
	// Load Loan records from text file
	public void loadLoans(Library library) {
		try (BufferedReader reader = new BufferedReader(new FileReader(Loan_File))) {
			String line;
			
			while ((line = reader.readLine()) != null) {
				String[] data = line.split("\\|", -1);
				
				if (data.length != 7) {
					throw new IllegalArgumentException("Invalid loan record: " + line);
				}
				
				Book book = library.searchBook(data[1]);
				Member member = library.searchMember(data[2]);
				
				if (book == null || member == null) {
					throw new IllegalArgumentException("Missing book or member for loan: " + data[0]);
				}
				Loan loan = new Loan(data[0], book, member, LocalDate.parse(data[3]), Integer.parseInt(data[4]));
				
				if (!data[5].equals("null")) {
					loan.restoreReturnDetails(LocalDate.parse(data[5]), Double.parseDouble(data[6]));
				} else {
					member.restoreBorrowedBook(book);
				}
				
				library.restoreLoan(loan);
			}
		} catch (IOException e) {
			throw new IllegalStateException("Error loading loan records.");
		}
	}
	
	// Save all system records
	public void saveAll(Library library) {
		saveBooks(library.getBooks());
		saveMembers(library.getMembers());
		saveLoans(library.getLoans());
	}
	
	// Load all system records
	public void loadAll(Library library) {
		loadBooks(library);
		loadMembers(library);
		loadLoans(library);
		library.validateBorrowedQuantities();
	}
}
