package com.demo.orders.repo;

import com.demo.orders.domain.CustomerTier;
import com.demo.orders.domain.OrderStatus;
import com.demo.orders.domain.ShippingType;
import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id
    private String id;

    @Enumerated(EnumType.STRING)
    private CustomerTier customerTier;

    private int subtotalCents;
    private int discountCents;
    private int shippingCents;
    private int totalCents;

    @Enumerated(EnumType.STRING)
    private ShippingType shippingType;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    protected OrderEntity() {}

    public OrderEntity(String id, CustomerTier customerTier, int subtotalCents, int discountCents,
                       int shippingCents, int totalCents, ShippingType shippingType, OrderStatus status) {
        this.id = id;
        this.customerTier = customerTier;
        this.subtotalCents = subtotalCents;
        this.discountCents = discountCents;
        this.shippingCents = shippingCents;
        this.totalCents = totalCents;
        this.shippingType = shippingType;
        this.status = status;
    }

    public String getId() { return id; }
    public CustomerTier getCustomerTier() { return customerTier; }
    public int getSubtotalCents() { return subtotalCents; }
    public int getDiscountCents() { return discountCents; }
    public int getShippingCents() { return shippingCents; }
    public int getTotalCents() { return totalCents; }
    public ShippingType getShippingType() { return shippingType; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}
