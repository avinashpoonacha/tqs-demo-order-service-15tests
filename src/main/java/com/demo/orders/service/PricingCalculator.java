package com.demo.orders.service;

import com.demo.orders.domain.CustomerTier;
import com.demo.orders.domain.ShippingType;

public class PricingCalculator {

    private final DiscountPolicy discountPolicy;
    private final ShippingCalculator shippingCalculator;

    public PricingCalculator(DiscountPolicy discountPolicy, ShippingCalculator shippingCalculator) {
        this.discountPolicy = discountPolicy;
        this.shippingCalculator = shippingCalculator;
    }

    public PricingResult price(CustomerTier tier, int subtotalCents) {
        int discount = discountPolicy.discountCents(tier, subtotalCents);
        var ship = shippingCalculator.calculate(subtotalCents);
        int total = Math.max(0, subtotalCents - discount + ship.shippingCents());
        return new PricingResult(subtotalCents, discount, ship.shippingCents(), total, ship.shippingType());
    }

    public record PricingResult(int subtotalCents, int discountCents, int shippingCents, int totalCents, ShippingType shippingType) {}
}
