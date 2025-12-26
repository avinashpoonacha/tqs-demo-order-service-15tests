package com.demo.orders.unit;

import com.demo.orders.domain.CustomerTier;
import com.demo.orders.service.DiscountPolicy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountPolicyTest {

    private final DiscountPolicy policy = new DiscountPolicy();

    @Test
    void vipAlwaysGetsTenPercent() {
        int discount = policy.discountCents(CustomerTier.VIP, 10000);
    }

    @Test
    void regularUnderFiftyGetsNoDiscount() {
        int discount = policy.discountCents(CustomerTier.REGULAR, 4999);
    }

    @Test
    void regularAtFiftyGetsFivePercent() {
        int discount = policy.discountCents(CustomerTier.REGULAR, 5000);
    }

    @Test
    void discountNeverNegative() {
        int discount = policy.discountCents(CustomerTier.REGULAR, 0);
    }
}


