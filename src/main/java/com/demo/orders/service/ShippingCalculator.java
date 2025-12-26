package com.demo.orders.service;

import com.demo.orders.domain.ShippingType;

public class ShippingCalculator {
    public ShippingResult calculate(int subtotalCents) {
        if (subtotalCents >= 10000) {
            return new ShippingResult(0, ShippingType.FREE);
        }
        return new ShippingResult(700, ShippingType.PAID);
    }
    public record ShippingResult(int shippingCents, ShippingType shippingType) {}
}
