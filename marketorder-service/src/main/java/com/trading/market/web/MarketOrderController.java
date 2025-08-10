package com.trading.market.web;

import java.io.InputStream;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trading.market.model.MarketOrder;
import com.trading.market.service.MarketOrderService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/api/marketorders")
@Validated
public class MarketOrderController {

    private final MarketOrderService service;
    private final ObjectMapper mapper;

    public MarketOrderController(MarketOrderService service, ObjectMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<MarketOrder> create(@Valid @RequestBody MarketOrder body) {
        return ResponseEntity.ok(service.save(body));
    }

    @GetMapping
    public List<MarketOrder> all() {
        return service.all();
    }

    //  return ALL matches
    @GetMapping("/{orderId}")
    public ResponseEntity<List<MarketOrder>> byOrderId(@PathVariable @Positive int orderId) {
        List<MarketOrder> orders = service.byOrderId(orderId);
        if (orders.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(orders);
    }

   
    @GetMapping("/summary/{orderId}")
    public ResponseEntity<List<String>> summary(@PathVariable int orderId) {
        List<MarketOrder> orders = service.byOrderId(orderId);
        if (orders.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<String> summaries = orders.stream()
            .map(m -> "Symbol=" + m.getSymbol()
                    + ", price=" + m.getPrice()
                    + ", exch=" + m.getTypeOfExchange_NYSE_TSE_Montreal())
            .toList();
        return ResponseEntity.ok(summaries);
    }

    // static JSON import: src/main/resources/data/marketorders.json
    @PostMapping("/import/static")
    public ResponseEntity<List<MarketOrder>> importStatic() throws Exception {
        try (InputStream in = new ClassPathResource("data/marketorders.json").getInputStream()) {
            List<MarketOrder> list = mapper.readValue(in, new TypeReference<List<MarketOrder>>() {});
            list.forEach(service::save);
            return ResponseEntity.ok(list);
        }
    }
}
