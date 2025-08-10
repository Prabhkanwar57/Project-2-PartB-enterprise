package com.trading.order.web;

import java.io.InputStream;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JavaType;

import com.trading.order.model.Order;
import com.trading.order.service.OrderService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/api/orders")
@Validated
public class OrderController {

    private final OrderService service;
    private final RestTemplate rest;
    private final ObjectMapper mapper;

    public OrderController(OrderService service, RestTemplate rest, ObjectMapper mapper) {
        this.service = service;
        this.rest = rest;
        this.mapper = mapper;
    }

    // ---------- CRUD ----------
    @PostMapping
    public ResponseEntity<Order> create(@Valid @RequestBody Order body) {
        return ResponseEntity.ok(service.save(body));
    }

    @GetMapping
    public List<Order> all() {
        return service.all();
    }

    // return ALL matching orders
    @GetMapping("/{orderId}")
    public ResponseEntity<List<Order>> byOrderId(@PathVariable @Positive int orderId) {
        List<Order> orders = service.byOrderId(orderId);
        if (orders.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(orders);
    }

    @DeleteMapping("/doc/{id}")
    public ResponseEntity<Void> deleteDoc(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- Import from bundled static JSON ----------
    @PostMapping("/import/static")
    public ResponseEntity<List<Order>> importStatic() throws Exception {
        try (InputStream in = new ClassPathResource("data/orders.json").getInputStream()) {
            List<Order> list = mapper.readValue(in, new TypeReference<List<Order>>() {});
            list.forEach(service::save);
            return ResponseEntity.ok(list);
        }
    }

    // ---------- Simple debug: fetch the JSON "file" and echo it ----------
    @GetMapping("/import/echo")
    public ResponseEntity<?> echoSource(@RequestParam("url") String url) {
        try {
            String json = rest.getForObject(url, String.class);
            return ResponseEntity.ok(json);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(java.util.Map.of("error", "fetch_failed", "message", e.getMessage()));
        }
    }

    // ---------- Import from URL ----------
    @PostMapping("/import/url")
    public ResponseEntity<?> importFromUrl(@RequestParam("url") String url) {
        try {
            String json = rest.getForObject(url, String.class);
            if (json == null || json.isBlank()) {
                return ResponseEntity.badRequest()
                    .body(java.util.Map.of("error", "empty_response", "message", "Source returned empty body"));
            }

            JavaType listType = mapper.getTypeFactory()
                                      .constructCollectionType(List.class, Order.class);
            List<Order> list = mapper.readValue(json, listType);

            list.forEach(service::save);
            return ResponseEntity.ok(list);

        } catch (org.springframework.web.client.HttpStatusCodeException ex) {
            return ResponseEntity.status(ex.getStatusCode())
                .body(java.util.Map.of("error", "fetch_failed",
                                       "status", ex.getRawStatusCode(),
                                       "message", ex.getResponseBodyAsString()));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(java.util.Map.of("error", "parse_or_save_failed",
                                       "exception", e.getClass().getName(),
                                       "message", e.getMessage()));
        }
    }

    // ---------- Inter-service call via Eureka ----------
    @GetMapping("/{orderId}/market-summary")
    public ResponseEntity<String> marketSummary(@PathVariable int orderId) {
        String response = rest.getForObject(
            "http://marketorder-service/api/marketorders/summary/" + orderId,
            String.class);
        return ResponseEntity.ok(response);
    }
}
