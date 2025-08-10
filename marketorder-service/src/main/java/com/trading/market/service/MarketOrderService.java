package com.trading.market.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.trading.market.model.MarketOrder;
import com.trading.market.repo.MarketOrderRepository;

@Service
public class MarketOrderService {

    private final MarketOrderRepository repo;

    public MarketOrderService(MarketOrderRepository repo) {
        this.repo = repo;
    }

    // Save a market order
    public MarketOrder save(MarketOrder m) {
        return repo.save(m);
    }

    // Get all market orders
    public List<MarketOrder> all() {
        return repo.findAll();
    }

    // return a list instead of Optional
    public List<MarketOrder> byOrderId(int id) {
        return repo.findByOrderId(id);
    }

    // Delete by _id
    public void deleteById(String id) {
        repo.deleteById(id);
    }
}
