package com.ecommerce.menu;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.ecommerce.model.Customer;
import com.ecommerce.model.Order;
import com.ecommerce.model.Product;
import com.ecommerce.service.CustomerService;
import com.ecommerce.service.OrderService;
import com.ecommerce.service.ProductService;
import com.ecommerce.util.InputUtil;
import com.ecommerce.util.UIUtil;

public class AdminMenu {

	// Displays the admin menu and handles admin actions.
	public static void show(Scanner scanner, ProductService productService, CustomerService customerService,
			OrderService orderService) {

		int choice = 0;

		do {
			UIUtil.header("ADMIN PORTAL");
			UIUtil.option("[1] Add Product");
			UIUtil.option("[2] View Products");
			UIUtil.option("[3] Search Product");
			UIUtil.option("[4] Update Product");
			UIUtil.option("[5] Delete Product");
			UIUtil.option("[6] View Customers");
			UIUtil.option("[7] Search Customer by ID");
			UIUtil.option("[8] View All Orders");
			UIUtil.option("[9] Back to Main Menu");
			UIUtil.footer();
			System.out.print("Enter choice: ");

			choice = InputUtil.readInt(scanner);

			if (choice == -1) {
				continue;
			}

			if (choice < 1 || choice > 9) {
				UIUtil.error("Invalid choice. Please enter valid choice.");
				continue;
			}

			try {
				switch (choice) {
				// 1. Add Product
				case 1:
					int pId;
					while (true) {
						System.out.print("Enter Product ID (or 'C' to cancel): ");
						pId = InputUtil.readInt(scanner);
						if (pId == -1)
							break;
						if (productService.findById(pId).isPresent()) {
							UIUtil.error("Product ID already exists. Please enter another ID.");
							continue;
						}
						break;
					}

					if (pId == -1) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					String pName;
					while (true) {
						System.out.print("Enter Product Name (or 'C' to cancel): ");
						pName = InputUtil.readStringWithSpecialChar(scanner);
						if ("cancel".equalsIgnoreCase(pName))
							break;
						if (productService.findByProductName(pName)) {
							UIUtil.error("Product name already exists. Please enter another name.");
							continue;
						}
						break;
					}
					if ("cancel".equalsIgnoreCase(pName)) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					System.out.print("Enter Category (or 'C' to cancel): ");
					String category = InputUtil.readStringWithSpecialChar(scanner);
					if ("cancel".equalsIgnoreCase(category)) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					System.out.print("Enter Price (or 'C' to cancel): ");
					double price = InputUtil.readDouble(scanner);
					if (price == -1) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					System.out.print("Enter Quantity (or 'C' to cancel): ");
					int qty = InputUtil.readInt(scanner);
					if (qty == -1) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					System.out.print("Enter Brand (or 'C' to cancel): ");
					String brand = InputUtil.readStringWithSpecialChar(scanner);
					if ("cancel".equalsIgnoreCase(brand)) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					UIUtil.showLoading("Adding Product");
					productService.addProduct(new Product(pId, pName, category, price, qty, brand));
					UIUtil.success("Product added successfully.");
					break;

				// 2. View Products
				case 2:
					UIUtil.header("ALL PRODUCTS");
					List<Product> products = productService.getAllProducts();
					UIUtil.printProductTable(products);
					break;

				// 3. Search Product
				case 3:
					UIUtil.header("Search Products");
					UIUtil.option("[1] Search by ID");
					UIUtil.option("[2] Search by Name");
					UIUtil.option("[3] Search by Category");
					UIUtil.footer();
					System.out.print("Enter search choice (or 'C' to cancel): ");
					int searchChoice = InputUtil.readInt(scanner);

					if (searchChoice == -1) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					if (searchChoice == 1) {
						System.out.print("Enter ID (or 'C' to cancel): ");
						int searchId = InputUtil.readInt(scanner);
						if (searchId == -1) {
							UIUtil.warning("Operation cancelled.");
							break;
						}
						Product foundById = productService.getProductById(searchId);
						if (foundById == null) {
							UIUtil.warning("No products found.");
						} else {
							UIUtil.header("SEARCH RESULTS");
							 List<Product> result = new ArrayList<>();
							 result.add(foundById);
							UIUtil.printProductTable(result);
						}
					} else if (searchChoice == 2) {
						System.out.print("Enter Name (or 'C' to cancel): ");
						String searchName = InputUtil.readStringWithSpecialChar(scanner);
						if ("cancel".equalsIgnoreCase(searchName)) {
							UIUtil.warning("Operation cancelled.");
							break;
						}
						List<Product> found = productService.searchProductsByName(searchName);
						if (found.isEmpty()) {
							UIUtil.warning("No products found.");
						} else {
							UIUtil.header("SEARCH RESULTS");
							UIUtil.printProductTable(found);
						}
					} else if (searchChoice == 3) {
						System.out.print("Enter Category (or 'C' to cancel): ");
						String searchCategory = InputUtil.readStringWithSpecialChar(scanner);
						if ("cancel".equalsIgnoreCase(searchCategory)) {
							UIUtil.warning("Operation cancelled.");
							break;
						}
						List<Product> found = productService.searchProductsByCategory(searchCategory);
						if (found.isEmpty()) {
							UIUtil.warning("No products found.");
						} else {
							UIUtil.header("SEARCH RESULTS");
							UIUtil.printProductTable(found);
						}
					} else {
						UIUtil.error("Invalid search choice.");
					}
					break;

				// 4. Update Product
				case 4:
					System.out.print("Enter Product ID to update (or 'C' to cancel): ");
					int updateId = InputUtil.readInt(scanner);
					if (updateId == -1) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					Product productToUpdate = productService.getProductById(updateId);

					UIUtil.header("UPDATE PRODUCT");
					UIUtil.option("[1] Update Price");
					UIUtil.option("[2] Update Quantity");
					UIUtil.footer();
					System.out.print("Enter choice (or 'C' to cancel): ");
					int updateChoice = InputUtil.readInt(scanner);
					if (updateChoice == -1) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					if (updateChoice < 1 || updateChoice > 2) {
						UIUtil.error("Invalid choice. Please enter 1 or 2.");
						continue;
					}

					if (updateChoice == 1) {
						System.out.println("Current Price: $" + productToUpdate.getPrice());
						System.out.print("Enter new price (or 'C' to cancel): ");
						double newPrice = InputUtil.readDouble(scanner);
						if (newPrice == -1) {
							UIUtil.warning("Operation cancelled.");
							break;
						}

						if (UIUtil.confirmAction(scanner, "Update price to $" + newPrice + "?")) {
							productService.updateProductPrice(updateId, newPrice);
							UIUtil.success("Product price updated successfully.");
						} else {
							UIUtil.info("Update aborted.");
						}
					} else if (updateChoice == 2) {
						System.out.println("Current Quantity: " + productToUpdate.getQuantity());
						System.out.print("Enter new quantity (or 'C' to cancel): ");
						int newQuantity = InputUtil.readInt(scanner);
						if (newQuantity == -1) {
							UIUtil.warning("Operation cancelled.");
							break;
						}

						if (UIUtil.confirmAction(scanner, "Update quantity to " + newQuantity + "?")) {
							productService.updateProductQuantity(updateId, newQuantity);
							UIUtil.success("Product quantity updated successfully.");
						} else {
							UIUtil.info("Update aborted.");
						}
					}
					break;

				// 5. Delete Product
				case 5:
					System.out.print("Enter Product ID to delete (or 'C' to cancel): ");
					int deleteId = InputUtil.readInt(scanner);
					if (deleteId == -1) {
						UIUtil.warning("Operation cancelled.");
						break;
					}
					Product pToDelete = productService.getProductById(deleteId); // Just to verify it exists

					if (UIUtil.confirmAction(scanner, "Delete product '" + pToDelete.getProductName() + "'?")) {
						productService.deleteProduct(deleteId);
						UIUtil.success("Product deleted successfully.");
					} else {
						UIUtil.info("Deletion aborted.");
					}
					break;

				case 6:
					UIUtil.header("ALL CUSTOMERS");
					List<Customer> customers = customerService.getAllCustomers();
					if (customers.isEmpty()) {
						UIUtil.warning("No customers registered.");
					} else {
						System.out.println(UIUtil.BLACK
								+ "---------------------------------------------------------------------------------"
								+ UIUtil.RESET);
						System.out.printf(
								UIUtil.BLACK + UIUtil.BOLD + "%-5s | %-15s | %-20s | %-12s | %-15s%n" + UIUtil.RESET,
								"ID", "Name", "Email", "Mobile", "Address");
						System.out.println(UIUtil.BLACK
								+ "---------------------------------------------------------------------------------"
								+ UIUtil.RESET);
						for (Customer c : customers) {
							System.out.printf("%-5d | %-15s | %-20s | %-12d | %-15s%n", c.getCustomerId(), c.getName(),
									c.getEmail(), c.getMobile(), c.getAddress());
						}
						System.out.println(UIUtil.BLACK
								+ "---------------------------------------------------------------------------------"
								+ UIUtil.RESET);
					}
					break;

				// 7. Search Customer by ID
				case 7:
					System.out.print("Enter Customer ID (or 'C' to cancel): ");
					int customerId = InputUtil.readInt(scanner);
					if (customerId == -1) {
						UIUtil.warning("Operation cancelled.");
						break;
					}
					Customer customerFoundById = customerService.getCustomerById(customerId);
					if (customerFoundById == null) {
						UIUtil.warning("No customer found.");
					} else {
						UIUtil.header("SEARCH RESULTS");
						 List<Customer> result = new ArrayList<>();
						    result.add(customerFoundById);
						    System.out.println(UIUtil.BLACK
									+ "---------------------------------------------------------------------------------"
									+ UIUtil.RESET);
							System.out.printf(
									UIUtil.BLACK + UIUtil.BOLD + "%-5s | %-15s | %-20s | %-12s | %-15s%n" + UIUtil.RESET,
									"ID", "Name", "Email", "Mobile", "Address");
							System.out.println(UIUtil.BLACK
									+ "---------------------------------------------------------------------------------"
									+ UIUtil.RESET);
							for (Customer c : result) {
								System.out.printf("%-5d | %-15s | %-20s | %-12d | %-15s%n", c.getCustomerId(), c.getName(),
										c.getEmail(), c.getMobile(), c.getAddress());
							}
							System.out.println(UIUtil.BLACK
									+ "---------------------------------------------------------------------------------"
									+ UIUtil.RESET);
					}
					break;

				// 8. View All Orders
				case 8:
					UIUtil.header("ALL ORDERS");
					List<Order> allOrders = orderService.getAllOrders();
					UIUtil.printOrdersTable(allOrders);
					break;

				// 9. Exit
				case 9:
					UIUtil.info("Returning to Main Menu...");
					break;

				default:
					UIUtil.error("Invalid choice.");
				}

			} catch (Exception e) {
				UIUtil.error("Error: " + e.getMessage());
			}
		} while (choice != 9);
	}
}