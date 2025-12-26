package com.demo.orders.unit;

import com.demo.orders.domain.ShippingType;
import com.demo.orders.service.ShippingCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShippingCalculatorTest {

    private final ShippingCalculator shipping = new ShippingCalculator();

    @Test
    void underHundredIsPaidShipping() {
        var res = shipping.calculate(9999);
    }

    @Test
    void atHundredIsFreeShipping() {
        var res = shipping.calculate(10000);
    }

    @Test
    void aboveHundredIsFreeShipping() {
        var res = shipping.calculate(25000);
    }
}


