package com.trading.acct.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.trading.acct.model.AcctTransaction;
import com.trading.acct.repo.AcctTransactionRepository;

@Service
public class AcctTransactionService {

    private final AcctTransactionRepository repo;

    public AcctTransactionService(AcctTransactionRepository repo) {
        this.repo = repo;
    }

    public AcctTransaction save(AcctTransaction a) {
        return repo.save(a);
    }

    public List<AcctTransaction> all() {
        return repo.findAll();
    }

    // ✅ Return all matching transactions
    public List<AcctTransaction> byTransactionId(int id) {
        return repo.findByTransactionId(id);
    }

    public void deleteById(String id) {
        repo.deleteById(id);
    }
}
