package com.ecommerce.service;

import com.ecommerce.exception.CustomerNotFoundException;
import com.ecommerce.exception.InsufficientStockException;
import com.ecommerce.exception.InvalidQuantityException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.model.CartItem;
import com.ecommerce.model.Product;
import com.ecommerce.repository.CustomerRepository;

import java.util.List;
import java.util.Optional;

public class CartService {
	private CustomerRepository customerRepository;
	private ProductService productService;

	public CartService(CustomerRepository customerRepository, ProductService productService) {
		this.customerRepository = customerRepository;
		this.productService = productService;
	}

	private void checkCustomerExists(int customerId) throws CustomerNotFoundException {
		if (customerId != -1) {
			customerRepository.findById(customerId)
					.orElseThrow(() -> new CustomerNotFoundException("Customer not found"));
		}
	}

	// Adds a product to customer's cart
	public void addProductToCart(int customerId, int productId, int quantity) throws CustomerNotFoundException,
			ProductNotFoundException, InsufficientStockException, InvalidQuantityException {

		if (quantity <= 0)
			throw new InvalidQuantityException("Quantity must be greater than 0");

		checkCustomerExists(customerId);
		Product product = productService.getProductById(productId);

		if (product.getQuantity() < quantity) {
			throw new InsufficientStockException("Not enough stock for product: " + product.getProductName());
		}

		List<CartItem> cart = customerRepository.getCartByCustomerId(customerId);
		Optional<CartItem> existingItem = cart.stream().filter(item -> item.getProductId() == productId).findFirst();

		if (existingItem.isPresent()) {
			CartItem item = existingItem.get();
			int newQuantity = item.getQuantity() + quantity;
			if (product.getQuantity() < newQuantity) {
				throw new InsufficientStockException("Not enough stock for product: " + product.getProductName());
			}
			item.setQuantity(newQuantity);
		} else {
			cart.add(new CartItem(product.getProductId(), product.getProductName(), product.getPrice(), quantity));
		}

		customerRepository.updateCart(customerId, cart);
	}

	// Removes a product from customer's cart
	public void removeProductFromCart(int customerId, int productId) throws CustomerNotFoundException {
		checkCustomerExists(customerId);
		List<CartItem> cart = customerRepository.getCartByCustomerId(customerId);
		cart.removeIf(item -> item.getProductId() == productId);
		customerRepository.updateCart(customerId, cart);
	}

	public List<CartItem> viewCart(int customerId) throws CustomerNotFoundException, ProductNotFoundException {
		checkCustomerExists(customerId);
		List<CartItem> cart = customerRepository.getCartByCustomerId(customerId);

		// Get latest price of every product
		for (CartItem item : cart) {
			Product product = productService.getProductById(item.getProductId());
			item.setPrice(product.getPrice());
		}

		return cart;
	}

	// Calculating total value of products in cart
	public double calculateTotalCartValue(int customerId) throws CustomerNotFoundException, ProductNotFoundException {
		checkCustomerExists(customerId);
		List<CartItem> cart = customerRepository.getCartByCustomerId(customerId);
		double total = 0;

		for (CartItem item : cart) {
			Product product = productService.getProductById(item.getProductId());
			total += product.getPrice() * item.getQuantity();
		}
		return total;
	}

	// Clears the customer's cart
	public void clearCart(int customerId) throws CustomerNotFoundException {
		checkCustomerExists(customerId);
		customerRepository.clearCart(customerId);
	}

	// Updates the quantity of a product in the cart
	public void updateProductQuantity(int customerId, int productId, int newQuantity) throws CustomerNotFoundException,
			ProductNotFoundException, InsufficientStockException, InvalidQuantityException {

		if (newQuantity <= 0) {
			throw new InvalidQuantityException("Quantity must be greater than 0");
		}
		checkCustomerExists(customerId);
		Product product = productService.getProductById(productId);

		if (product.getQuantity() < newQuantity) {
			throw new InsufficientStockException("Not enough stock for product: " + product.getProductName());
		}

		List<CartItem> cart = customerRepository.getCartByCustomerId(customerId);
		Optional<CartItem> existingItem = cart.stream().filter(item -> item.getProductId() == productId).findFirst();

		if (existingItem.isPresent()) {
			CartItem item = existingItem.get();
			item.setQuantity(newQuantity);
			customerRepository.updateCart(customerId, cart);
		} else {
			throw new ProductNotFoundException("Product is not available in the cart");
		}
	}

	// Merging the GuestCart and ProductCart
	public void mergeGuestCart(int loggedInCustomerId) throws CustomerNotFoundException {
		
		// there is no merging due to itself (guest) 
		if (loggedInCustomerId == -1) {
			return;
		}

		// there is no merging due to empty cart 
		List<CartItem> guestCart = customerRepository.getCartByCustomerId(-1);
		if (guestCart == null || guestCart.isEmpty()) {
			return;
		}

		List<CartItem> userCart = customerRepository.getCartByCustomerId(loggedInCustomerId);

		// iteration on guestCart for merging with customerCart(userCart)
		for (CartItem guestItem : guestCart) {
			Optional<CartItem> existingItem = userCart.stream()
					.filter(item -> item.getProductId() == guestItem.getProductId()).findFirst();
			try {
				Product product = productService.getProductById(guestItem.getProductId());
				if (existingItem.isPresent()) {
					CartItem item = existingItem.get();
					int newQty = item.getQuantity() + guestItem.getQuantity();
					if (newQty > product.getQuantity()) {
						newQty = product.getQuantity();
					}
					item.setQuantity(newQty);
				} else {
					int newQty = guestItem.getQuantity();
					if (newQty > product.getQuantity()) {
						newQty = product.getQuantity();
					}
					if (newQty > 0) {
						userCart.add(new CartItem(guestItem.getProductId(), guestItem.getProductName(),
								product.getPrice(), newQty));
					}
				}
			} catch (ProductNotFoundException e) {
				System.out.println("Product '" + guestItem.getProductName()+ "' is deleted by Admin so not in your cart.");
			}
		}

		customerRepository.updateCart(loggedInCustomerId, userCart);
		customerRepository.clearCart(-1);
	}
}
