package com.ecommerce.menu;

import java.util.Scanner;

import com.ecommerce.service.CartService;
import com.ecommerce.service.CustomerService;
import com.ecommerce.service.OrderService;
import com.ecommerce.service.ProductService;
import com.ecommerce.util.InputUtil;
import com.ecommerce.util.UIUtil;

public class MainMenu {

	// Displays the main menu and handles application navigation.
	public static void show(Scanner scanner, ProductService productService, CustomerService customerService,
			CartService cartService, OrderService orderService) {

		int choice;

		do {

			UIUtil.header("E-COMMERCE");
			UIUtil.option("[1] Admin");
			UIUtil.option("[2] Customer");
			UIUtil.option("[3] Exit");
			UIUtil.footer();

			System.out.print("Enter choice: ");
			choice = InputUtil.readInt(scanner);
			if (choice == -1) {
				continue;
			}

			switch (choice) {
			case 1:
				AdminMenu.show(scanner, productService, customerService, orderService);
				break;

			case 2:
				CustomerMenu.show(scanner, customerService, productService, cartService, orderService);
				break;

			case 3:
				UIUtil.success("Application closed successfully.");
				break;

			default:
				UIUtil.error("Invalid choice. Please enter 1, 2 or 3.");
			}

		} while (choice != 3);
	}
}