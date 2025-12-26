package com.demo.orders.api;

import com.demo.orders.domain.OrderStatus;
import com.demo.orders.domain.ShippingType;

public record OrderResponse(
        String id,
        int subtotalCents,
        int discountCents,
        int shippingCents,
        int totalCents,
        ShippingType shippingType,
        OrderStatus status
) {}
