package com.ecommerce.main;

import java.util.Scanner;

import com.ecommerce.menu.MainMenu;
import com.ecommerce.repository.CustomerRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.CartService;
import com.ecommerce.service.CustomerService;
import com.ecommerce.service.OrderService;
import com.ecommerce.service.ProductService;
import com.ecommerce.util.DataInitializer;

public class EcomApp {

	// Starts the E-Commerce application from here...
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
        
		// repository 
		ProductRepository productRepository = new ProductRepository();
		CustomerRepository customerRepository = new CustomerRepository();
		OrderRepository orderRepository = new OrderRepository();

		//service
		ProductService productService = new ProductService(productRepository);
		CustomerService customerService = new CustomerService(customerRepository);
		CartService cartService = new CartService(customerRepository, productService);
		OrderService orderService = new OrderService(orderRepository, cartService, productService);

		//loading dummy data
		DataInitializer.load(productService, customerService);

		//Calling Main menu
		MainMenu.show(scanner, productService, customerService, cartService, orderService);

		scanner.close();
	}
}