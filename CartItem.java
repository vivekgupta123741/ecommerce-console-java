package com.ecommerce.model;

public class CartItem {
	private int productId;
	private String productName;
	private double price;
	private int quantity;

	public CartItem(int productId, String productName, double price, int quantity) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}

	public int getProductId() {
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public double getPrice() {
		return price;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public double getTotalPrice() {
		return this.price * this.quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "CartItem [ProductID=" + productId + ", Name=" + productName + ", Price=" + price + ", Quantity="
				+ quantity + ", Total=" + getTotalPrice() + "]";
	}
}
