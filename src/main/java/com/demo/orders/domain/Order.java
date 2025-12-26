package com.demo.orders.domain;

import java.util.List;
import java.util.Objects;

public record Order(
        String id,
        CustomerTier customerTier,
        List<LineItem> items,
        int subtotalCents,
        int discountCents,
        int shippingCents,
        int totalCents,
        ShippingType shippingType,
        OrderStatus status
) {
    public Order {
        Objects.requireNonNull(id);
        Objects.requireNonNull(customerTier);
        Objects.requireNonNull(items);
        Objects.requireNonNull(shippingType);
        Objects.requireNonNull(status);
    }
}
