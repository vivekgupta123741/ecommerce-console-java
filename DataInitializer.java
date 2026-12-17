package com.ecommerce.util;

import com.ecommerce.model.Customer;
import com.ecommerce.model.Product;
import com.ecommerce.service.CustomerService;
import com.ecommerce.service.ProductService;

public class DataInitializer {

	// Loads sample products and customers into the application.
	public static void load(ProductService productService, CustomerService customerService) {

		try {

			productService.addProduct(new Product(101, "Laptop", "Electronics", 1200.00, 10, "Dell"));
			productService.addProduct(new Product(102, "Smartphone", "Electronics", 800.00, 20, "Samsung"));
			productService.addProduct(new Product(103, "Headphones", "Accessories", 150.00, 50, "Sony"));
			productService.addProduct(new Product(104, "Desk Chair", "Furniture", 200.00, 15, "IKEA"));
			productService.addProduct(new Product(105, "Notebook", "Stationery", 5.00, 100, "Moleskine"));

			customerService.registerCustomer(new Customer(1, "Abhi", "abhi@user.com", "password", 1234567890, "BTM"));
			customerService.registerCustomer(new Customer(2, "Aakash", "akash@user.com", "password", 1987654321, "BTM2nd"));

		} catch (Exception e) {

			UIUtil.error("Error when loading sample data: " + e.getMessage());
		}
	}
}