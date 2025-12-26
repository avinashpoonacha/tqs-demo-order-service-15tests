package com.demo.orders.api;

import com.demo.orders.domain.CustomerTier;
import com.demo.orders.domain.LineItem;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateOrderRequest(
        @NotNull CustomerTier customerTier,
        @Valid @Size(min = 1) List<LineItem> items
) {}
