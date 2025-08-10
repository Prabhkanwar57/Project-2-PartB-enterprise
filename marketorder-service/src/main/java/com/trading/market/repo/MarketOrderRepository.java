package com.trading.market.repo;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.trading.market.model.MarketOrder;

public interface MarketOrderRepository extends MongoRepository<MarketOrder, String> {
    // ✅ Return all market orders that match the given orderId
    List<MarketOrder> findByOrderId(int orderId);
}
