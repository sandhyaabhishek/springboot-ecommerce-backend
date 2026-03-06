package com.example.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    // Place order
    public Order placeOrder(Order order) {
        return repository.save(order);
    }

    // Get all orders
    public List<Order> getOrders() {
        return repository.findAll();
    }
}