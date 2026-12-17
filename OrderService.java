package com.ecommerce.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import com.ecommerce.exception.CustomerNotFoundException;
import com.ecommerce.exception.InsufficientStockException;
import com.ecommerce.exception.InvalidOrderException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.model.CartItem;
import com.ecommerce.model.Order;
import com.ecommerce.model.OrderStatus;
import com.ecommerce.model.Product;
import com.ecommerce.repository.OrderRepository;

public class OrderService {
	private OrderRepository orderRepository;
	private CartService cartService;
	private ProductService productService;

	public OrderService(OrderRepository orderRepository, CartService cartService, ProductService productService) {
		this.orderRepository = orderRepository;
		this.cartService = cartService;
		this.productService = productService;
	}

//    // Places an order for the customer
//    public Order placeOrder(int customerId) throws CustomerNotFoundException, InvalidOrderException, ProductNotFoundException, InsufficientStockException {
//        List<CartItem> cart = cartService.viewCart(customerId);
//        if (cart == null || cart.isEmpty()) {
//            throw new InvalidOrderException("Cannot place order. Cart is empty.");
//        }
//
//        double totalAmount = cartService.calculateTotalCartValue(customerId);
////        String orderId = UUID.randomUUID().toString();
//        Random random = new Random();
//        String orderId = "ORD-" + random.nextInt(90000);
//        Order order = new Order(orderId, customerId, new ArrayList<>(cart), totalAmount, OrderStatus.DELIVERED, LocalDateTime.now());
//
//        // Check inventory for all items first
//        for (CartItem item : cart) {
//            Product p = productService.getProductById(item.getProductId());
//            if (p.getQuantity() < item.getQuantity()) {
//                throw new InsufficientStockException("Not enough stock for product: " + p.getProductName() + ". Available: " + p.getQuantity());
//            }
//        }
//
//        // Deduct inventory
//        for (CartItem item : cart) {
//            Product p = productService.getProductById(item.getProductId());
//            productService.updateProductQuantity(p.getProductId(), p.getQuantity() - item.getQuantity());
//        }
//
//        orderRepository.addOrder(order);
//        cartService.clearCart(customerId);
//        return order;
//    }

	// Places an order for the customer
	public Order placeOrder(int customerId) throws CustomerNotFoundException, InvalidOrderException,
			ProductNotFoundException, InsufficientStockException {

		// Get cart
		List<CartItem> cart = cartService.viewCart(customerId);
		if (cart == null || cart.isEmpty()) {
			throw new InvalidOrderException("Cannot place order. Cart is empty.");
		}

		// Refresh latest product prices
		for (CartItem item : cart) {
			Product product = productService.getProductById(item.getProductId());
			item.setPrice(product.getPrice());
		}

		// Calculate total using latest prices
		double totalAmount = cart.stream().mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();

		// Generate order ID
		Random random = new Random();
		String orderId = "ORD-" + random.nextInt(90000);

		// Create order
		Order order = new Order(orderId, customerId, new ArrayList<>(cart), totalAmount, OrderStatus.DELIVERED,
				LocalDateTime.now());

		// Check inventory for all items first
		for (CartItem item : cart) {
			Product p = productService.getProductById(item.getProductId());
			if (p.getQuantity() < item.getQuantity()) {
				throw new InsufficientStockException("Not enough stock for product: " + p.getProductName() + ". Available: " + p.getQuantity());
			}
		}

		// Deduct inventory
		for (CartItem item : cart) {
			Product p = productService.getProductById(item.getProductId());
			productService.updateProductQuantity(p.getProductId(), p.getQuantity() - item.getQuantity());
		}

		// Save order
		orderRepository.addOrder(order);

		// Clear cart
		cartService.clearCart(customerId);
		return order;
	}

	// Views order details
	public Order viewOrderDetails(String orderId) throws InvalidOrderException {
		return orderRepository.getAllOrders().stream().filter(o -> o.getOrderId().equals(orderId)).findFirst()
				.orElseThrow(() -> new InvalidOrderException("Order ID not found: " + orderId));
	}

	// Views all orders of a customer
	public List<Order> viewAllOrdersOfCustomer(int customerId) {
		return orderRepository.getAllOrders().stream().filter(o -> o.getCustomerId() == customerId)
				.collect(Collectors.toList());
	}

	// Cancels an order and returns products to inventory
	public void cancelOrder(String orderId) throws InvalidOrderException, ProductNotFoundException {
		Order order = viewOrderDetails(orderId);
		if (order.getOrderStatus() == OrderStatus.CANCELLED) {
			throw new InvalidOrderException("Cannot cancel order with status: " + order.getOrderStatus());
		}
		order.setOrderStatus(OrderStatus.CANCELLED);

		// Update inventory
		for (CartItem item : order.getCartItems()) {
			Product p = productService.getProductById(item.getProductId());
			productService.updateProductQuantity(p.getProductId(), p.getQuantity() + item.getQuantity());
		}
	}

	// Gets all orders
	public List<Order> getAllOrders() {
		return orderRepository.getAllOrders();
	}
}
