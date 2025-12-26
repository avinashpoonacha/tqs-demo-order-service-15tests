package com.demo.orders.api;

import com.demo.orders.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderRequest req) {
        var order = service.create(req.customerTier(), req.items());
        return ResponseEntity.ok(toResponse(order));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> get(@PathVariable String id) {
        var order = service.get(id);
        return ResponseEntity.ok(toResponse(order));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancel(@PathVariable String id) {
        service.cancel(id);
        return ResponseEntity.noContent().build();
    }

    private static OrderResponse toResponse(com.demo.orders.domain.Order o) {
        return new OrderResponse(
            o.id(), o.subtotalCents(), o.discountCents(), o.shippingCents(), o.totalCents(), o.shippingType(), o.status()
        );
    }
}
