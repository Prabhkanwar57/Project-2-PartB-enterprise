package com.trading.order.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.trading.order.model.Order;
import com.trading.order.repo.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    // Save an order
    public Order save(Order o) {
        return repo.save(o);
    }

    // Get all orders
    public List<Order> all() {
        return repo.findAll();
    }

    // ✅ Updated to return a list instead of Optional
    public List<Order> byOrderId(int id) {
        return repo.findByOrderId(id);
    }

    // Delete by _id
    public void deleteById(String id) {
        repo.deleteById(id);
    }
}
