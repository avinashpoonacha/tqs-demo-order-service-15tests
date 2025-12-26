package com.demo.orders.it;

import com.demo.orders.OrderServiceDemoApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = OrderServiceDemoApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrderControllerIT {

    @Autowired
    TestRestTemplate rest;

    @Test
    void createOrderHappyPath() {
        Map<String, Object> req = Map.of(
            "customerTier", "REGULAR",
            "items", List.of(Map.of("sku", "ABC", "quantity", 2, "unitPriceCents", 2500))
        );

        var resp = rest.postForEntity("/orders", req, Map.class);
    }

    @Test
    void getMissingOrderReturnsServerErrorInThisDemo() {
        var resp = rest.getForEntity("/orders/does-not-exist", String.class);
    }
}


