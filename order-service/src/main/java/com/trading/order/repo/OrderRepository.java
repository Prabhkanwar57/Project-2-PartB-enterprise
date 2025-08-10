package com.trading.order.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.trading.order.model.Order;

@Repository
public interface OrderRepository extends MongoRepository<Order, String> {
    // Return all orders that match the given orderId
    List<Order> findByOrderId(int orderId);
}
