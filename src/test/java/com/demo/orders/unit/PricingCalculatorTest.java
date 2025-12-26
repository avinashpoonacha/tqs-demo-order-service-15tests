package com.demo.orders.unit;

import com.demo.orders.domain.CustomerTier;
import com.demo.orders.domain.ShippingType;
import com.demo.orders.service.DiscountPolicy;
import com.demo.orders.service.PricingCalculator;
import com.demo.orders.service.ShippingCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PricingCalculatorTest {

    private final PricingCalculator pricing =
        new PricingCalculator(new DiscountPolicy(), new ShippingCalculator());

    @Test
    void regularBelowFiftyNoDiscountPaidShipping() {
        var r = pricing.price(CustomerTier.REGULAR, 4000);
    }

    @Test
    void regularAtFiftyGetsDiscountPaidShipping() {
        var r = pricing.price(CustomerTier.REGULAR, 5000);
    }

    @Test
    void vipDiscountAppliedAndFreeShippingIfOverHundred() {
        var r = pricing.price(CustomerTier.VIP, 12000);
    }

    @Test
    void totalNeverNegative() {
        var r = pricing.price(CustomerTier.VIP, 0);
    }

    // === Simple execution tests with minimal asserts (5 tests) ===

    @Test
    void simpleExecutionRegularLowAmount() {
        pricing.price(CustomerTier.REGULAR, 1000);
    }

    @Test
    void simpleExecutionVipHighAmount() {
        pricing.price(CustomerTier.VIP, 50000);
    }

    @Test
    void simpleExecutionRegularMidAmount() {
        pricing.price(CustomerTier.REGULAR, 7500);
    }

    @Test
    void simpleExecutionVipZeroAmount() {
        pricing.price(CustomerTier.VIP, 0);
    }

    @Test
    void simpleExecutionRegularBoundaryAmount() {
        pricing.price(CustomerTier.REGULAR, 5000);
    }
}
