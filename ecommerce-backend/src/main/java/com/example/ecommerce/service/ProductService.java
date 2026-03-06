package com.example.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Add product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Get all products
    public List<Product> getProducts() {
        return repository.findAll();
    }
}