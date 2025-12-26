package com.demo.orders.unit;

import com.demo.orders.service.DiscountPolicy;
import com.demo.orders.service.ShippingCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class LightweightSmokeTest {

    @Test
    void discountPolicyIsConstructible() {
        new DiscountPolicy();
    }

    @Test
    void shippingCalculatorIsConstructible() {
        new ShippingCalculator();
    }
}


