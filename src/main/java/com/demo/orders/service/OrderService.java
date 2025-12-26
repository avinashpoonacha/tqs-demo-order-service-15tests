package com.demo.orders.service;

import com.demo.orders.domain.CustomerTier;
import com.demo.orders.domain.LineItem;
import com.demo.orders.domain.Order;
import com.demo.orders.domain.OrderStatus;
import com.demo.orders.repo.OrderEntity;
import com.demo.orders.repo.OrderJpaRepository;
import com.demo.orders.util.Ids;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

    private final OrderJpaRepository repo;
    private final PricingCalculator pricing;

    public OrderService(OrderJpaRepository repo) {
        this.repo = repo;
        this.pricing = new PricingCalculator(new DiscountPolicy(), new ShippingCalculator());
    }

    @Transactional
    public Order create(CustomerTier tier, List<LineItem> items) {
        String id = Ids.newId();
        int subtotal = items.stream().mapToInt(LineItem::subtotalCents).sum();
        var p = pricing.price(tier, subtotal);

        OrderEntity e = new OrderEntity(
            id, tier, p.subtotalCents(), p.discountCents(), p.shippingCents(), p.totalCents(), p.shippingType(), OrderStatus.CREATED
        );
        repo.save(e);

        return new Order(
            id, tier, items, p.subtotalCents(), p.discountCents(), p.shippingCents(), p.totalCents(), p.shippingType(), OrderStatus.CREATED
        );
    }

    @Transactional(readOnly = true)
    public Order get(String id) {
        var e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
        return new Order(
            e.getId(), e.getCustomerTier(), List.of(), e.getSubtotalCents(), e.getDiscountCents(), e.getShippingCents(),
            e.getTotalCents(), e.getShippingType(), e.getStatus()
        );
    }

    @Transactional
    public void cancel(String id) {
        var e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
        e.setStatus(OrderStatus.CANCELLED);
        repo.save(e);
    }
}
