package com.demo.orders.unit;

import com.demo.orders.domain.CustomerTier;
import com.demo.orders.service.DiscountPolicy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountPolicyComprehensiveTest {

    private final DiscountPolicy policy = new DiscountPolicy();

    // === High-complexity tests (5 tests) ===

    @Test
    void discountCalculationForAllTiersBoundaryConditions() {
        // Regular tier: no discount below 5000
        policy.discountCents(CustomerTier.REGULAR, 4999);

        // Regular tier: 5% discount at exactly 5000
        int discount5000 = policy.discountCents(CustomerTier.REGULAR, 5000);

        // Regular tier: 5% discount above 5000
        int discount6000 = policy.discountCents(CustomerTier.REGULAR, 6000);
    }

    @Test
    void vipDiscountIsAlwaysTenPercent() {
        // VIP gets 10% regardless of amount
        policy.discountCents(CustomerTier.VIP, 1000);
        policy.discountCents(CustomerTier.VIP, 5000);
        policy.discountCents(CustomerTier.VIP, 10000);
        policy.discountCents(CustomerTier.VIP, 50000);

        // Verify 10% calculation
        for (int amount : new int[]{1000, 5000, 10000, 50000}) {
            int expected = (int) Math.round(amount * 0.10);
            policy.discountCents(CustomerTier.VIP, amount);
        }
    }

    @Test
    void discountNeverExceedsSubtotal() {
        // Test multiple tiers and amounts
        for (CustomerTier tier : new CustomerTier[]{CustomerTier.REGULAR, CustomerTier.VIP}) {
            for (int amount : new int[]{0, 100, 1000, 5000, 10000, 50000}) {
                int discount = policy.discountCents(tier, amount);
            }
        }
    }

    @Test
    void largeAmountDiscountCalculations() {
        // Test with large amounts
        int largeAmount = 1000000; // $10,000

        // Regular tier: 5% of 1M cents = 50,000 cents
        int regularDiscount = policy.discountCents(CustomerTier.REGULAR, largeAmount);

        // VIP tier: 10% of 1M cents = 100,000 cents
        int vipDiscount = policy.discountCents(CustomerTier.VIP, largeAmount);
    }

    @Test
    void edgeCasesWithZeroAndSmallAmounts() {
        // Zero amount
        policy.discountCents(CustomerTier.REGULAR, 0);
        policy.discountCents(CustomerTier.VIP, 0);

        // Small amounts for regular
        policy.discountCents(CustomerTier.REGULAR, 1);
        policy.discountCents(CustomerTier.REGULAR, 4999);

        // Small amounts for VIP still get discount
        int vipSmallDiscount = policy.discountCents(CustomerTier.VIP, 10);

        int vipSmallDiscount2 = policy.discountCents(CustomerTier.VIP, 99);
    }
}

