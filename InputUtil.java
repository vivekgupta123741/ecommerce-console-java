package com.ecommerce.util;

import java.util.Scanner;

public class InputUtil {

	public static int readInt(Scanner scanner) {
		// Reads integer from user input
		while (true) {
			try {
				String input = scanner.nextLine().trim();
				if (input.equalsIgnoreCase("cancel") || input.equalsIgnoreCase("c")) {
					return -1;
				}
				return Integer.parseInt(input);
			} catch (NumberFormatException e) {
				System.out.println("Invalid input format. Please enter a valid number (or type 'C' to cancel).");
				System.out.print("Try again: ");
			}
		}
	}

	public static double readDouble(Scanner scanner) {
		// Reads double from user input
		while (true) {
			try {
				String input = scanner.nextLine().trim();
				if (input.equalsIgnoreCase("cancel") || input.equalsIgnoreCase("c")) {
					return -1.0;
				}
				return Double.parseDouble(input);
			} catch (NumberFormatException e) {
				System.out.println("Invalid input format. Please enter a valid decimal number (or type 'C' to cancel).");
				System.out.print("Try again: ");
			}
		}
	}

	public static String readStringWithSpecialChar(Scanner scanner) {
		// Reads string with special characters from user
		while (true) {
			String input = scanner.nextLine().trim();
			if (input.equalsIgnoreCase("cancel") || input.equalsIgnoreCase("c")) {
				return "cancel";
			}
			if (input.matches(".*[a-zA-Z].*") && input.matches("[a-zA-Z0-9@_ ]+")) {
				return input;
			}
			System.out.println("Invalid input. Only letters, numbers, @, _ and spaces are allowed. (or type 'C' to cancel)");
			System.out.print("Enter again : ");
		}
	}
	
	public static String readUserEmail(Scanner scanner) {
		// Reads user email from user input
	    while (true) {
	        String input = scanner.nextLine().trim();
	        if (input.equalsIgnoreCase("cancel") || input.equalsIgnoreCase("c")) {
	            return "cancel";
	        }
	        if (input.matches("^[a-zA-Z0-9._%+-]+@user\\.com$")) {
	            return input;
	        }

	        System.out.println("Invalid email. Email must end with @user.com (or type 'C' to cancel)");
	        System.out.print("Enter again : ");
	    }
	}


}