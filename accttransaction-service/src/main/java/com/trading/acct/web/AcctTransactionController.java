package com.trading.acct.web;

import java.io.InputStream;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trading.acct.model.AcctTransaction;
import com.trading.acct.service.AcctTransactionService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/api/accttx")
@Validated
public class AcctTransactionController {

    private final AcctTransactionService service;
    private final ObjectMapper mapper;

    public AcctTransactionController(AcctTransactionService service, ObjectMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<AcctTransaction> create(@Valid @RequestBody AcctTransaction body) {
        return ResponseEntity.ok(service.save(body));
    }

    @GetMapping
    public List<AcctTransaction> all() {
        return service.all();
    }

    // return all matches instead of Optional
    @GetMapping("/{transactionId}")
    public ResponseEntity<List<AcctTransaction>> byId(@PathVariable @Positive int transactionId) {
        List<AcctTransaction> transactions = service.byTransactionId(transactionId);
        if (transactions.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(transactions);
    }

    // static JSON import: src/main/resources/data/accttx.json
    @PostMapping("/import/static")
    public ResponseEntity<List<AcctTransaction>> importStatic() throws Exception {
        try (InputStream in = new ClassPathResource("data/accttx.json").getInputStream()) {
            List<AcctTransaction> list = mapper.readValue(in, new TypeReference<List<AcctTransaction>>() {});
            list.forEach(service::save);
            return ResponseEntity.ok(list);
        }
    }
}
