package com.ecommerce.repository;

import com.ecommerce.model.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepository {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Optional<Product> findById(int id) {
        return products.stream().filter(p -> p.getProductId() == id).findFirst();
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }
}
