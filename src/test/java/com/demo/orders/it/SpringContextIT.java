package com.demo.orders.it;

import com.demo.orders.OrderServiceDemoApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(classes = OrderServiceDemoApplication.class)
class SpringContextIT {

    @Test
    void contextLoads() {
    }
}


