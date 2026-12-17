package com.ecommerce.model;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
	private String orderId;
	private int customerId;
	private List<CartItem> cartItems;
	private double totalAmount;
	private OrderStatus orderStatus;
	private LocalDateTime orderDate;

	public Order(String orderId, int customerId, List<CartItem> cartItems, double totalAmount, OrderStatus orderStatus,
			LocalDateTime orderDate) {
		this.orderId = orderId;
		this.customerId = customerId;
		this.cartItems = cartItems;
		this.totalAmount = totalAmount;
		this.orderStatus = orderStatus;
		this.orderDate = orderDate;
	}

	public String getOrderId() {
		return orderId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public List<CartItem> getCartItems() {
		return cartItems;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public OrderStatus getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	@Override
	public String toString() {
		return "Order [OrderID=" + orderId + ", CustomerID=" + customerId + ", TotalAmount=" + totalAmount + ", Status="
				+ orderStatus + ", Date=" + orderDate + "]";
	}
}
