package com.ecommerce.menu;

import java.util.List;
import java.util.Scanner;

import com.ecommerce.model.CartItem;
import com.ecommerce.model.Customer;
import com.ecommerce.model.Order;
import com.ecommerce.model.Product;
import com.ecommerce.service.CartService;
import com.ecommerce.service.CustomerAuth;
import com.ecommerce.service.CustomerService;
import com.ecommerce.service.OrderService;
import com.ecommerce.service.ProductService;
import com.ecommerce.util.InputUtil;
import com.ecommerce.util.UIUtil;

public class CustomerMenu {

	// Displays the customer menu and handles customer actions.
	public static void show(Scanner scanner, CustomerService customerService, ProductService productService,
			CartService cartService, OrderService orderService) {

		int loggedInCustomerId = -1; // -1 for Guest

		while (true) {
			Customer current = null;
			if (loggedInCustomerId != -1) {
				try {
					current = customerService.getCustomerById(loggedInCustomerId);
				} catch (Exception e) {
					loggedInCustomerId = -1;
				}
			}

			if (loggedInCustomerId == -1) {
				UIUtil.header("CUSTOMER MENU (Guest)");
			} else {
				UIUtil.header("CUSTOMER MENU: " + current.getName());
			}

			UIUtil.option("[1] View Products");
			UIUtil.option("[2] Search Product");
			UIUtil.option("[3] View Product Details");
			UIUtil.option("[4] Add Product to Cart");
			UIUtil.option("[5] View Cart");
			UIUtil.option("[6] Update Cart Quantity");
			UIUtil.option("[7] Remove Product from Cart");
			UIUtil.option("[8] Place Order");
			UIUtil.option("[9] View Order History");

			if (loggedInCustomerId == -1) {
				UIUtil.option("[10] Login");
				UIUtil.option("[11] Register");
				UIUtil.option("[12] Exit");
			} else {
				UIUtil.option("[10] Cancel Order");
				UIUtil.option("[11] View My Profile");
				UIUtil.option("[12] Update Address");
				UIUtil.option("[13] Logout");
				UIUtil.option("[14] Exit");
			}
			UIUtil.footer();
			System.out.print("Enter choice: ");

			int choice = InputUtil.readInt(scanner);
			if (choice == -1) {
				continue;
			}

			int mappedChoice = -1;

			if (loggedInCustomerId == -1) {
				if (choice >= 1 && choice <= 9) mappedChoice = choice;
				else if (choice == 10) mappedChoice = 13; // Login
				else if (choice == 11) mappedChoice = 14; // Register
				else if (choice == 12) return; // Exit
				else {
					UIUtil.printError("Invalid choice.");
					continue;
				}
			} else {
				if (choice >= 1 && choice <= 12) mappedChoice = choice;
				else if (choice == 13) mappedChoice = 15; // Logout
				else if (choice == 14) return; // Exit
				else {
					UIUtil.printError("Invalid choice.");
					continue;
				}
			}

			try {
				switch (mappedChoice) {
				// 1. View Products
				case 1:
					UIUtil.printHeader("PRODUCTS LIST");
					List<Product> products = productService.getAllProducts();
					UIUtil.printProductTable(products);
					break;

				// 2. Search Product
				case 2:
					UIUtil.header("Search Products");
					UIUtil.option("[1] Search by Product Name");
					UIUtil.option("[2] Search by Category");
					UIUtil.option("[3] Search by Brand");
					UIUtil.option("[4] Search by Price Range");
					UIUtil.footer();
					System.out.print("Enter your choice (or 'C' to cancel): ");

					int searchChoice = InputUtil.readInt(scanner);
					if (searchChoice == -1) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					if (searchChoice < 1 || searchChoice > 4) {
						UIUtil.error("Invalid choice. Please enter 1, 2, 3 or 4.");
						continue;
					}

					List<Product> found = null;
					switch (searchChoice) {
					case 1:
						System.out.print("Enter product name: ");
						String pName = InputUtil.readStringWithSpecialChar(scanner);
						if ("cancel".equalsIgnoreCase(pName))
							break;
						found = productService.searchProductsByName(pName);
						break;
					case 2:
						System.out.print("Enter category: ");
						String catName = InputUtil.readStringWithSpecialChar(scanner);
						if ("cancel".equalsIgnoreCase(catName))
							break;
						found = productService.searchProductsByCategory(catName);
						break;
					case 3:
						System.out.print("Enter brand: ");
						String brandName = InputUtil.readStringWithSpecialChar(scanner);
						if ("cancel".equalsIgnoreCase(brandName))
							break;
						found = productService.searchProductsByBrand(brandName);
						break;
					case 4:
						System.out.print("Enter minimum price: ");
						double minPrice = InputUtil.readDouble(scanner);
						if (minPrice < 0) {
							UIUtil.printError("Invalid minimum price.");
							break;
						}
						System.out.print("Enter maximum price: ");
						double maxPrice = InputUtil.readDouble(scanner);
						if (maxPrice < 0 || maxPrice < minPrice) {
							UIUtil.printError("Invalid price range.");
							break;
						}
						found = productService.searchProductsByPriceRange(minPrice, maxPrice);
						break;
					}

					if (found != null) {
						if (found.isEmpty()) {
							UIUtil.printWarning("No products found.");
						} else {
							UIUtil.printHeader("SEARCH RESULTS");
							UIUtil.printProductTable(found);
						}
					}
					break;

				// 3. View Product Details
				case 3:
					System.out.print("Enter Product ID: ");
					int pId = InputUtil.readInt(scanner);
					if (pId == -1) break;
					try {
						Product p = productService.getProductById(pId);
						System.out.println("\nProduct Found:");
						System.out.println("ID: " + p.getProductId());
						System.out.println("Name: " + p.getProductName());
						System.out.println("Price: " + p.getPrice());
						System.out.println("Category: " + p.getCategory());
						System.out.println("Brand: " + p.getBrand());
						System.out.println("Available Quantity: " + p.getQuantity() + "\n");
					} catch (Exception e) {
						UIUtil.error("Product not found.");
					}
					break;

				// 4. Add Product to Cart
				case 4:
					System.out.print("Enter product name: ");
					String nameQuery = InputUtil.readStringWithSpecialChar(scanner);
					if ("cancel".equalsIgnoreCase(nameQuery)) break;
					
					List<Product> matchesProducts = productService.searchProductsByName(nameQuery);
					if (matchesProducts == null || matchesProducts.isEmpty()) {
						UIUtil.error("No product found matching: " + nameQuery);
						break;
					}
					
					Product selectedProduct = null;
					if (matchesProducts.size() == 1) {
						selectedProduct = matchesProducts.get(0);
						System.out.println("\nProduct Found:");
						System.out.println("ID: " + selectedProduct.getProductId());
						System.out.println("Name: " + selectedProduct.getProductName());
						System.out.println("Price: " + selectedProduct.getPrice());
						System.out.println("Available Quantity: " + selectedProduct.getQuantity() + "\n");
					} else {
						System.out.println("\nMatching Products:\n");
						for (int i = 0; i < matchesProducts.size(); i++) {
							Product p = matchesProducts.get(i);
							System.out.println((i + 1) + ". ID: " + p.getProductId() + " | Name: " + p.getProductName() + " | Price: " + p.getPrice() +" | Quantity: "+p.getQuantity());
						}
						System.out.print("\nSelect product (enter number 1-" + matchesProducts.size() + "): ");
						int sel = InputUtil.readInt(scanner);
						if (sel >= 1 && sel <= matchesProducts.size()) {
							selectedProduct = matchesProducts.get(sel - 1);
						} else {
							UIUtil.error("Invalid selection.");
							break;
						}
					}
					
					if (selectedProduct.getQuantity() <= 0) {
						UIUtil.error("Product is out of stock.");
						break;
					}
					
					System.out.print("Enter quantity: ");
					int cartQuantity = InputUtil.readInt(scanner);
					if (cartQuantity <= 0) {
						UIUtil.error("Invalid quantity.");
						break;
					}
					
					if (cartQuantity > selectedProduct.getQuantity()) {
						UIUtil.error("Cannot add to cart. Only " + selectedProduct.getQuantity() + " available.");
						break;
					}
					
					cartService.addProductToCart(loggedInCustomerId, selectedProduct.getProductId(), cartQuantity);
					UIUtil.success("Added to cart " + UIUtil.CART);
					break;

				// 5. View Cart
				case 5:
					UIUtil.printHeader("MY CART");
					List<CartItem> cart = cartService.viewCart(loggedInCustomerId);
					double total = cartService.calculateTotalCartValue(loggedInCustomerId);
					UIUtil.printCartTable(cart, total);
					break;

				// 6. Update Product Quantity
				case 6:
					List<CartItem> cartForUpdate = cartService.viewCart(loggedInCustomerId);
					if (cartForUpdate.isEmpty()) {
						UIUtil.printWarning("You dont have any product in cart...Please add product first!! ");
						break;
					}

					System.out.print("Enter Product ID: ");
					int updateProductId = InputUtil.readInt(scanner);
					if (updateProductId == -1)
						break;

					System.out.print("Enter New Quantity: ");
					int newQuantity = InputUtil.readInt(scanner);
					if (newQuantity == -1)
						break;

					cartService.updateProductQuantity(loggedInCustomerId, updateProductId, newQuantity);
					UIUtil.printSuccess("Cart quantity updated.");
					break;

				// 7. Remove Product from Cart
				case 7:
					List<CartItem> cartForRemove = cartService.viewCart(loggedInCustomerId);
					if (cartForRemove.isEmpty()) {
						UIUtil.printWarning("Cart is empty so cannot remove product.");
						break;
					}

					System.out.print("Enter Product ID to remove: ");
					int removeProductId = InputUtil.readInt(scanner);
					if (removeProductId == -1)
						break;
					cartService.removeProductFromCart(loggedInCustomerId, removeProductId);
					UIUtil.printSuccess("Removed from cart.");
					break;

				// 8. Place Order
				case 8:
					if (loggedInCustomerId == -1) {
						System.out.println("You must login or register before placing an order.");
						System.out.println("1. Login");
						System.out.println("2. Register");
						System.out.println("3. Back");
						System.out.print("Select choice: ");
						int authChoice = InputUtil.readInt(scanner);
						if (authChoice == 1) {
							loggedInCustomerId = CustomerAuth.handleLogin(scanner, customerService);
							if (loggedInCustomerId != -1) {
								cartService.mergeGuestCart(loggedInCustomerId);
							} else {
								break;
							}
						} else if (authChoice == 2) {
							loggedInCustomerId = CustomerAuth.handleRegister(scanner, customerService);
							if (loggedInCustomerId != -1) {
								// Merging GuestCart and CustomerCart
								cartService.mergeGuestCart(loggedInCustomerId);
							} else {
								break;
							}
						} else {
							break;
						}
					}

					List<CartItem> placeOrderCart = cartService.viewCart(loggedInCustomerId);
					if (placeOrderCart == null || placeOrderCart.isEmpty()) {
						UIUtil.warning("Cart is empty. Cannot place order.");
						break;
					}
					UIUtil.header("ORDER REVIEW");
					UIUtil.printCartTable(placeOrderCart, cartService.calculateTotalCartValue(loggedInCustomerId));

					if (UIUtil.confirmAction(scanner, "Place this order?")) {
						UIUtil.showLoading(" ✓ ORDER PLACED");
						System.out.println("         ↓      ");
						UIUtil.showLoading(" ✓ SHIPPED");
						System.out.println("         ↓      ");
						UIUtil.showLoading(" ✓ DELIVERED");
						Order placedOrder = orderService.placeOrder(loggedInCustomerId);

						Customer currentCust = customerService.getCustomerById(loggedInCustomerId);
						UIUtil.printReceipt(placedOrder, currentCust.getName(), currentCust.getAddress());
						UIUtil.success("Order placed successfully!");
					} else {
						UIUtil.warning("Order cancelled by user.");
					}
					break;

				// 9. View My Orders
				case 9:
					if (loggedInCustomerId == -1) {
						UIUtil.error("Please login or register to view order history.");
						break;
					}
					UIUtil.printHeader("MY ORDERS");
					List<Order> myOrders = orderService.viewAllOrdersOfCustomer(loggedInCustomerId);
					UIUtil.printOrdersTable(myOrders);
					break;

				// 10. Cancel Order
				case 10:
					if (loggedInCustomerId == -1) {
						UIUtil.error("Please login or register to use this feature.");
						break;
					}
					List<Order> myOrdersForcacle = orderService.viewAllOrdersOfCustomer(loggedInCustomerId);
					if (myOrdersForcacle.isEmpty()) {
						UIUtil.warning("No orders found to cancel.");
						break;
					}

					System.out.print("Enter Order ID to cancel (or 'C' to exit): ");
					String orderId = scanner.nextLine().trim();
					if ("cancel".equalsIgnoreCase(orderId) || "c".equalsIgnoreCase(orderId)) {
						UIUtil.warning("Operation cancelled.");
						break;
					}

					if (UIUtil.confirmAction(scanner, "Are you sure you want to cancel order " + orderId + "?")) {
						orderService.cancelOrder(orderId);
						UIUtil.success("Order cancelled successfully.");
					} else {
						UIUtil.info("Order cancellation aborted.");
					}
					break;

				// 11. View My Profile
				case 11:
					if (loggedInCustomerId == -1) {
						UIUtil.error("Please login or register to use this feature.");
						break;
					}
					UIUtil.header("MY PROFILE");
					Customer me = customerService.getCustomerById(loggedInCustomerId);
					System.out.println("ID       : " + me.getCustomerId());
					System.out.println("Name     : " + me.getName());
					System.out.println("Email    : " + me.getEmail());
					System.out.println("Mobile   : " + me.getMobile());
					System.out.println("Address  : " + me.getAddress());
					System.out.println();
					break;

				// 12. Update Address
				case 12:
					if (loggedInCustomerId == -1) {
						UIUtil.error("Please login or register to use this feature.");
						break;
					}
					Customer currentUser = customerService.getCustomerById(loggedInCustomerId);
					System.out.println("Current Address: " + currentUser.getAddress());
					System.out.print("Enter new Address (or 'C' to cancel): ");
					String newAddress = InputUtil.readStringWithSpecialChar(scanner);
					if ("cancel".equalsIgnoreCase(newAddress)) {
						UIUtil.warning("Operation cancelled.");
						break;
					}
					customerService.updateCustomerAddress(loggedInCustomerId, newAddress);
					UIUtil.success("Address updated successfully.");
					break;

				// 13. Login
				case 13:
					int newLoginId = CustomerAuth.handleLogin(scanner, customerService);
					if (newLoginId != -1) {
						loggedInCustomerId = newLoginId;
						cartService.mergeGuestCart(loggedInCustomerId);
					}
					break;

				// 14. Register
				case 14:
					int newRegId = CustomerAuth.handleRegister(scanner, customerService);
					if (newRegId != -1) {
						loggedInCustomerId = newRegId;
						cartService.mergeGuestCart(loggedInCustomerId);
					}
					break;

				// 15. Logout
				case 15:
					loggedInCustomerId = -1;
					UIUtil.printAction("Logged out. See you next time!");
					break;
				default:
					UIUtil.printError("Invalid choice.");
				}
			} catch (Exception e) {
				UIUtil.printError("Error: " + e.getMessage());
			}
		}
	}

	
}