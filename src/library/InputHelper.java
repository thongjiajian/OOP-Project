package library;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;

public class InputHelper {
	
	private final Scanner input;
	
	public InputHelper(Scanner input) {
		this.input = input;
	}
	
	// Read and validate text input
	public String readText(String message) {
		while (true) {
			System.out.print(message);
			String text = input.nextLine().trim();
			
			if (text.isEmpty()) {
				
				System.out.println("Input cannot be empty.");
				
			} else if (text.contains("|")) {
				
				System.out.println("Input cannot contain the | symbol");
				
			} else {
				
				return text;
			}
		}
	}
	
	// Read and validate integer input
	public int readInt(String message) {
		while (true) {
			System.out.print(message);
			
			try {
				return Integer.parseInt(input.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a whole number");
			}
		}
	}
	
	// Read and validate decimal input
	public double readDouble(String message) {
		while (true) {
			System.out.print(message);
			
			try {
				
				double value = Double.parseDouble(input.nextLine().trim());
				
				if (Book.isValidPrice(value)) {
					
					return value;
					
				}
				
				System.out.println("Please enter a valid non-negative number.");
				
			} catch (NumberFormatException e) {
				
				System.out.println("Invalid input. Please enter a number.");
				
			}
		}
	}
	
	// Read and validate stock quantity
	public int readStockQuantity(String message) {
	    while (true) {
	        int quantity = readInt(message);

	        try {
	            Book.validateStockQuantity(quantity, 0);
	            return quantity;

	        } catch (IllegalArgumentException e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}
	
	// Read and validate date input 
	public LocalDate readDate(String message) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("uuuu-M-d").withResolverStyle(ResolverStyle.STRICT);
		
		while (true) {
			System.out.print(message);
			String date = input.nextLine().trim();
			
			try {
				return LocalDate.parse(date, formatter);
			} catch (DateTimeParseException e) {
				System.out.println("Invalid date. Please use YYYY-MM-DD.");
			}
		}
	}
	
	public String readOptionalText(String message, String currentValue) {
	    while (true) {
	        System.out.print(message + " [" + currentValue + "]: ");
	        String value = input.nextLine().trim();

	        if (value.isEmpty()) {
	            return currentValue;
	        }

	        if (value.contains("|")) {
	            System.out.println("Input cannot contain '|'.");
	        } else {
	            return value;
	        }
	    }
	}
	
	public LocalDate readOptionalDate(String message, LocalDate currentValue) {
	    DateTimeFormatter formatter = DateTimeFormatter
	            .ofPattern("uuuu-M-d")
	            .withResolverStyle(ResolverStyle.STRICT);

	    while (true) {
	        System.out.print(message + " [" + currentValue + "]: ");
	        String value = input.nextLine().trim();

	        if (value.isEmpty()) {
	            return currentValue;
	        }

	        try {
	            return LocalDate.parse(value, formatter);
	        } catch (DateTimeParseException e) {
	            System.out.println("Invalid date. Please use YYYY-MM-DD.");
	        }
	    }
	}
	
	public double readOptionalDouble(String message, double currentValue) {
	    while (true) {
	        System.out.printf("%s [%.2f]: ", message, currentValue);
	        String value = input.nextLine().trim();

	        if (value.isEmpty()) {
	            return currentValue;
	        }

	        try {
	            double number = Double.parseDouble(value);

	            if (Book.isValidPrice(number)) {
	                return number;
	            }

	            System.out.println("Please enter a valid non-negative number.");

	        } catch (NumberFormatException e) {
	            System.out.println("Invalid number. Please try again.");
	        }
	    }
	}
	
	public int readOptionalStock(String message, int currentValue,
	        int borrowedBooks) {

	    while (true) {
	        System.out.print(message + " [" + currentValue + "]: ");
	        String value = input.nextLine().trim();

	        if (value.isEmpty()) {
	            return currentValue;
	        }

	        try {
	            int quantity = Integer.parseInt(value);

	            Book.validateStockQuantity(quantity, borrowedBooks);

	            return quantity;

	        } catch (NumberFormatException e) {
	            System.out.println("Please enter a valid integer.");

	        } catch (IllegalArgumentException e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}
	
	public String readName(String message) {
	    while (true) {
	        String name = readText(message);

	        if (Member.isValidName(name)) {
	            return name;
	        }

	        System.out.println("Invalid name. Please enter a valid name.");
	    }
	}
	
	public String readEmail(String message) {
	    while (true) {
	        String email = readText(message);

	        if (Member.isValidEmail(email)) {
	            return email;
	        }

	        System.out.println("Invalid email format. Please try again.");
	    }
	}
	
	public boolean confirmAction(String message) {
	    while (true) {
	        String choice = readText(message + " (Y/N): ");

	        if (choice.equalsIgnoreCase("Y")) {
	            return true;
	        } else if (choice.equalsIgnoreCase("N")) {
	            return false;
	        }

	        System.out.println("Invalid choice. Please enter Y or N.");
	    }
	}
	
	// Wait before returning to the menu
	public void pause() {
		
		System.out.print("\nPress Enter to continue........");
		input.nextLine();
	}
	
}
