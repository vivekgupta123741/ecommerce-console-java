package com.ecommerce.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;

public class ProductService {
	private ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	// Adds a new product
	public void addProduct(Product product) {
		if (product.getPrice() <= 0) {
			throw new IllegalArgumentException("Invalid price");
		}

		if (product.getQuantity() < 0) {
			throw new IllegalArgumentException("Invalid quantity");
		}
		productRepository.addProduct(product);
	}

	// Finds product by ID
	public Optional<Product> findById(int id) {
		return productRepository.findById(id);
	}

	// Checks if product exists by name
	public boolean findByProductName(String productName) {
		return productRepository.getAllProducts().stream()
				.anyMatch(p -> p.getProductName().equalsIgnoreCase(productName));
	}

	// Gets all products
	public List<Product> getAllProducts() {
		return productRepository.getAllProducts();
	}

	// Gets product by ID
	public Product getProductById(int id) throws ProductNotFoundException {
		return productRepository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " does not exist."));
	}

	// Searches products by name
	public List<Product> searchProductsByName(String name) {
		return productRepository.getAllProducts().stream()
				.filter(p -> p.getProductName().toLowerCase().contains(name.toLowerCase()))
				.collect(Collectors.toList());
	}

	// Searches products by category, including partial category matches.
	public List<Product> searchProductsByCategory(String category) {
		return productRepository.getAllProducts().stream()
				.filter(p -> p.getCategory().toLowerCase().contains(category.toLowerCase()))
				.collect(Collectors.toList());
	}

	// Searches products by brand
	public List<Product> searchProductsByBrand(String brand) {
		return productRepository.getAllProducts().stream()
				.filter(p -> p.getBrand().toLowerCase().contains(brand.toLowerCase())).collect(Collectors.toList());
	}

	// Searches products by price range
	public List<Product> searchProductsByPriceRange(double minPrice, double maxPrice) {
		return productRepository.getAllProducts().stream()
				.filter(p -> p.getPrice() >= minPrice && p.getPrice() <= maxPrice).collect(Collectors.toList());
	}

	// Updates product price
	public void updateProductPrice(int id, double newPrice) throws ProductNotFoundException {
		Product p = getProductById(id);
		if (newPrice <= 0) {
	        throw new IllegalArgumentException("Price must be greater than 0");
	    }
		p.setPrice(newPrice);
	}

	// Updates product quantity
	public void updateProductQuantity(int id, int newQuantity) throws ProductNotFoundException {
		Product p = getProductById(id);
		p.setQuantity(newQuantity);
	}

	// Deletes a product
	public void deleteProduct(int id) throws ProductNotFoundException {
		Product p = getProductById(id);
		productRepository.removeProduct(p);
	}
}
