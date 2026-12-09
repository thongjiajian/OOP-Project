package library_reference;

import java.util.Scanner;

public class LibraryController_ref {

	private final Scanner input;
	private final Library library;
	
	public LibraryController() {
		input = new Scanner(System.in);
		library = new Library("Sunway University Library");
	}
	
	public void start() {
		int choice;
		do {
			System.out.println("===================================");
			System.out.println(library.getLibraryName());
			System.out.println("===================================");
		}
	}
}
