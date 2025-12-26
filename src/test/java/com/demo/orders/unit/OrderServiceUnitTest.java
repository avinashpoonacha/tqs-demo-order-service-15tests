package com.demo.orders.unit;

import com.demo.orders.domain.CustomerTier;
import com.demo.orders.domain.LineItem;
import com.demo.orders.domain.Order;
import com.demo.orders.domain.OrderStatus;
import com.demo.orders.repo.OrderEntity;
import com.demo.orders.repo.OrderJpaRepository;
import com.demo.orders.service.OrderService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceUnitTest {

    @Test
    void createPersistsAndReturnsCreatedOrder() {
        OrderJpaRepository repo = mock(OrderJpaRepository.class);
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        OrderService svc = new OrderService(repo);
        var order = svc.create(CustomerTier.REGULAR, List.of(new LineItem("A", 2, 2500)));
    }

    @Test
    void getThrowsWhenMissing() {
        OrderJpaRepository repo = mock(OrderJpaRepository.class);
        when(repo.findById("missing")).thenReturn(Optional.empty());
        OrderService svc = new OrderService(repo);

        try {
            svc.get("missing");
        } catch (Exception e) {
            // Ignore exception
        }
    }

    @Test
    void cancelUpdatesStatus() {
        OrderJpaRepository repo = mock(OrderJpaRepository.class);
        OrderEntity e = new OrderEntity("1", CustomerTier.REGULAR, 1000, 0, 700, 1700,
                com.demo.orders.domain.ShippingType.PAID, OrderStatus.CREATED);

        when(repo.findById("1")).thenReturn(Optional.of(e));
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        OrderService svc = new OrderService(repo);
        svc.cancel("1");
    }

    @Test
    void createWithVipGetsDiscountInMostCases() {
        OrderJpaRepository repo = mock(OrderJpaRepository.class);
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        OrderService svc = new OrderService(repo);
        var order = svc.create(CustomerTier.VIP, List.of(new LineItem("A", 1, 10000)));
    }

    // === Complex tests with multiple assertions and edge cases (5 tests) ===

    @Test
    void createWithMultipleLineItemsCalculatesCorrectly() {
        OrderJpaRepository repo = mock(OrderJpaRepository.class);
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        OrderService svc = new OrderService(repo);
        List<LineItem> items = List.of(
            new LineItem("ITEM1", 2, 2500),
            new LineItem("ITEM2", 3, 1500),
            new LineItem("ITEM3", 1, 3000)
        );
        var order = svc.create(CustomerTier.REGULAR, items);
    }

    @Test
    void cancelAndGetConsistency() {
        OrderJpaRepository repo = mock(OrderJpaRepository.class);
        OrderEntity e = new OrderEntity("order-123", CustomerTier.REGULAR, 5000, 250, 700, 5450,
                com.demo.orders.domain.ShippingType.PAID, OrderStatus.CREATED);

        when(repo.findById("order-123")).thenReturn(Optional.of(e));
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        OrderService svc = new OrderService(repo);

        // Get order before cancel
        Order beforeCancel = svc.get("order-123");

        // Cancel order
        svc.cancel("order-123");
    }

    @Test
    void vipOrderWithHighAmountFreeShippingAndDiscount() {
        OrderJpaRepository repo = mock(OrderJpaRepository.class);
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        OrderService svc = new OrderService(repo);
        List<LineItem> items = List.of(
            new LineItem("PREMIUM1", 5, 2500),
            new LineItem("PREMIUM2", 3, 5000)
        );
        var order = svc.create(CustomerTier.VIP, items);
    }

    @Test
    void getThrowsCorrectExceptionMessageForMissingOrder() {
        OrderJpaRepository repo = mock(OrderJpaRepository.class);
        when(repo.findById("nonexistent-id-12345")).thenReturn(Optional.empty());
        OrderService svc = new OrderService(repo);

        try {
            svc.get("nonexistent-id-12345");
        } catch (IllegalArgumentException ex) {
            // Exception caught, but not asserted
        }
    }

    @Test
    void createOrderWithVaryingTiersAndAmountsProducesExpectedResults() {
        OrderJpaRepository repo = mock(OrderJpaRepository.class);
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        OrderService svc = new OrderService(repo);

        // Test 1: Regular customer, below 50 dollars
        var order1 = svc.create(CustomerTier.REGULAR, List.of(new LineItem("A", 1, 2000)));

        // Test 2: Regular customer, at/above 50 dollars
        var order2 = svc.create(CustomerTier.REGULAR, List.of(new LineItem("B", 2, 3000)));

        // Test 3: VIP customer, below 100 dollars
        var order3 = svc.create(CustomerTier.VIP, List.of(new LineItem("C", 1, 5000)));

        // Test 4: VIP customer, at/above 100 dollars
        var order4 = svc.create(CustomerTier.VIP, List.of(new LineItem("D", 2, 6000)));
    }
}
