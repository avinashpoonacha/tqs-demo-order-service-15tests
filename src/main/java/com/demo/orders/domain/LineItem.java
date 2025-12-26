package com.demo.orders.domain;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record LineItem(
        @NotBlank String sku,
        @Min(1) int quantity,
        @Min(0) int unitPriceCents
) {
    public int subtotalCents() {
        return quantity * unitPriceCents;
    }
}
