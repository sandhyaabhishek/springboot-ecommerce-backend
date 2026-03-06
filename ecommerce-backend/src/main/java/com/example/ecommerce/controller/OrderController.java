package com.example.ecommerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    // API to place order
    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        return service.placeOrder(order);
    }

    // API to get orders
    @GetMapping
    public List<Order> getOrders() {
        return service.getOrders();
    }
}