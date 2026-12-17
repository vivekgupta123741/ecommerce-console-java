package com.ecommerce.repository;

import com.ecommerce.model.Customer;
import com.ecommerce.model.CartItem;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Optional;

/**
 * Repository to manage Customer and Cart data in memory.
 */
public class CustomerRepository {
    private Map<Integer, Customer> customers = new HashMap<>();
    private Map<Integer, List<CartItem>> customerCarts = new HashMap<>();

    public void addCustomer(Customer customer) {
    	
    	 // Check duplicate ID
        if (customers.containsKey(customer.getCustomerId())) {
            throw new IllegalArgumentException("Customer ID already exists: " + customer.getCustomerId());
        }
        // Check duplicate Email
        boolean emailExists = customers.values().stream()
                .anyMatch(c -> c.getEmail().equalsIgnoreCase(customer.getEmail()));
        if (emailExists) {
            throw new IllegalArgumentException("Customer email already exists: " + customer.getEmail());
        }
        
        customers.put(customer.getCustomerId(), customer);
        customerCarts.put(customer.getCustomerId(), new ArrayList<>());
    }

    public Optional<Customer> findById(int id) {
        return Optional.ofNullable(customers.get(id));
    }

    public Optional<Customer> findByEmail(String email) {
        return customers.values().stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public Map<Integer, Customer> getAllCustomers() {
        return customers;
    }

    public List<CartItem> getCartByCustomerId(int customerId) {
        return customerCarts.getOrDefault(customerId, new ArrayList<>());
    }

    public void updateCart(int customerId, List<CartItem> cart) {
        customerCarts.put(customerId, cart);
    }

    public void clearCart(int customerId) {
        customerCarts.put(customerId, new ArrayList<>());
    }
}
