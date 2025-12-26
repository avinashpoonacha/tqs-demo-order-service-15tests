package com.demo.orders.service;

import com.demo.orders.domain.CustomerTier;

public class DiscountPolicy {
    public int discountCents(CustomerTier tier, int subtotalCents) {
        if (tier == CustomerTier.VIP) {
            return (int) Math.round(subtotalCents * 0.10);
        }
        if (subtotalCents >= 5000) {
            return (int) Math.round(subtotalCents * 0.05);
        }
        return 0;
    }
}
