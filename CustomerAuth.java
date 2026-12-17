package com.ecommerce.service;

import java.util.Scanner;

import com.ecommerce.model.Customer;
import com.ecommerce.util.InputUtil;
import com.ecommerce.util.UIUtil;

public class CustomerAuth {
	
	public static int handleLogin(Scanner scanner, CustomerService customerService) {
		System.out.print("Enter Email (or 'C' to cancel): ");
		String loginEmail = InputUtil.readUserEmail(scanner);
		if ("cancel".equalsIgnoreCase(loginEmail)) {
			UIUtil.warning("Operation cancelled.");
			return -1;
		}

		System.out.print("Enter Password (or 'C' to cancel): ");
		String loginPassword = InputUtil.readStringWithSpecialChar(scanner);
		if ("cancel".equalsIgnoreCase(loginPassword)) {
			UIUtil.warning("Operation cancelled.");
			return -1;
		}

		UIUtil.showLoading("Authenticating");

		try {
			Customer customer = customerService.login(loginEmail, loginPassword);
			UIUtil.printSuccess("Login successful. Welcome, " + customer.getName() + "!");
			return customer.getCustomerId();
		} catch (Exception e) {
			UIUtil.printError("Error: " + e.getMessage());
			return -1;
		}
	}

	public static int handleRegister(Scanner scanner, CustomerService customerService) {
		int cId;
		while (true) {
			System.out.print("Enter Customer ID (or 'C' to cancel): ");
			cId = InputUtil.readInt(scanner);
			if (cId == -1) return -1;
			if (customerService.findById(cId).isPresent()) {
				UIUtil.error("Customer ID already exists. Please enter another ID.");
				continue;
			}
			break;
		}

		System.out.print("Enter Name (or 'C' to cancel): ");
		String cName = InputUtil.readStringWithSpecialChar(scanner);
		if ("cancel".equalsIgnoreCase(cName)) {
			UIUtil.warning("Operation cancelled.");
			return -1;
		}

		String email;
		while (true) {
			System.out.print("Enter Email (or 'C' to cancel): ");
			email = InputUtil.readUserEmail(scanner);
			if ("cancel".equalsIgnoreCase(email)) return -1;
			if (customerService.findByEmail(email).isPresent()) {
				UIUtil.error("Email already exists. Please enter another email.");
				continue;
			}
			break;
		}

		System.out.print("Enter Password (or 'C' to cancel): ");
		String password = InputUtil.readStringWithSpecialChar(scanner);
		if ("cancel".equalsIgnoreCase(password)) {
			UIUtil.warning("Operation cancelled.");
			return -1;
		}

		System.out.print("Enter Mobile (or 'C' to cancel): ");
		int mobile = InputUtil.readInt(scanner);
		if (mobile == -1) {
			UIUtil.warning("Operation cancelled.");
			return -1;
		}

		System.out.print("Enter Address (or 'C' to cancel): ");
		String address = InputUtil.readStringWithSpecialChar(scanner);
		if ("cancel".equalsIgnoreCase(address)) {
			UIUtil.warning("Operation cancelled.");
			return -1;
		}

		UIUtil.showLoading("Registering customer");
		try {
			customerService.registerCustomer(new Customer(cId, cName, email, password, mobile, address));
			UIUtil.printSuccess("Registered successfully. Welcome " + cName + "!");
			return cId;
		} catch (Exception e) {
			UIUtil.printError("Error: " + e.getMessage());
			return -1;
		}
	}

}
