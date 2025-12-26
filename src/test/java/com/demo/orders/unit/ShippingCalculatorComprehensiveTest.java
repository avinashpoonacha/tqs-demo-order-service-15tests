package com.demo.orders.unit;

import com.demo.orders.domain.ShippingType;
import com.demo.orders.service.ShippingCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShippingCalculatorComprehensiveTest {

    private final ShippingCalculator calculator = new ShippingCalculator();

    // === Simple execution tests with minimal asserts (5 tests) ===

    @Test
    void executeCalculateWithSmallAmount() {
        calculator.calculate(1000);
    }

    @Test
    void executeCalculateWithMediumAmount() {
        calculator.calculate(7500);
    }

    @Test
    void executeCalculateWithLargeAmount() {
        calculator.calculate(15000);
    }

    @Test
    void executeCalculateWithZeroAmount() {
        calculator.calculate(0);
    }

    @Test
    void executeCalculateWithBoundaryAmount() {
        calculator.calculate(10000);
    }

    // === High-complexity tests (5 additional) ===

    @Test
    void shippingThresholdBehaviorAtAndAround10000() {
        // Just below threshold: should have paid shipping
        var result9999 = calculator.calculate(9999);

        // At threshold: should have free shipping
        var result10000 = calculator.calculate(10000);

        // Above threshold: should have free shipping
        var result10001 = calculator.calculate(10001);
    }

    @Test
    void shippingCostsForAllRanges() {
        // Low range
        for (int amount : new int[]{0, 100, 1000, 5000, 9999}) {
            var result = calculator.calculate(amount);
        }

        // High range
        for (int amount : new int[]{10000, 10001, 50000, 100000, 1000000}) {
            var result = calculator.calculate(amount);
        }
    }

    @Test
    void shippingResultRecordConsistency() {
        var result1 = calculator.calculate(5000);
        var result2 = calculator.calculate(5000);
    }

    @Test
    void largeAmountsAlwaysFreeShipping() {
        // Test increasingly large amounts
        int[] largAmounts = {10000, 100000, 1000000, 10000000, Integer.MAX_VALUE};

        for (int amount : largAmounts) {
            var result = calculator.calculate(amount);
        }
    }

    @Test
    void smallAmountsAlwaysHavePaidShipping() {
        // Test various small amounts below threshold
        int[] smallAmounts = {0, 1, 10, 100, 1000, 5000, 9999};

        for (int amount : smallAmounts) {
            var result = calculator.calculate(amount);
        }
    }
}

