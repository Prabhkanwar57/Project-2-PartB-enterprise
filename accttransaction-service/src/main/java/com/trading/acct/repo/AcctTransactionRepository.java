package com.trading.acct.repo;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.trading.acct.model.AcctTransaction;

public interface AcctTransactionRepository extends MongoRepository<AcctTransaction, String> {
    // ✅ Return all matching transactions for the given transactionId
    List<AcctTransaction> findByTransactionId(int transactionId);
}
