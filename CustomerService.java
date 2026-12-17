package com.ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ecommerce.exception.CustomerNotFoundException;
import com.ecommerce.exception.InvalidCredentialsException;
import com.ecommerce.model.Customer;
import com.ecommerce.repository.CustomerRepository;

public class CustomerService {
    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Registers a new customer
    public void registerCustomer(Customer customer) {
        customerRepository.addCustomer(customer);
    }

    // Authenticates customer login
    public Customer login(String email, String password) throws InvalidCredentialsException {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password."));
        
        if (!customer.getPassword().equals(password)) {
            throw new InvalidCredentialsException("Invalid email or password.");
        }
        
        return customer;
    }
    
    // Finds customer by ID
    public Optional<Customer> findById(int id) {
        return customerRepository.findById(id);
    }

    // Finds customer by email
    public Optional<Customer> findByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    // Gets customer by ID
    public Customer getCustomerById(int id) throws CustomerNotFoundException {
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer with ID " + id + " not found."));
    }

    // Updates customer address
    public void updateCustomerAddress(int id, String newAddress) throws CustomerNotFoundException {
        Customer c = getCustomerById(id);
        c.setAddress(newAddress);
    }

    // Gets all customers
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customerRepository.getAllCustomers().values());
    }
}
