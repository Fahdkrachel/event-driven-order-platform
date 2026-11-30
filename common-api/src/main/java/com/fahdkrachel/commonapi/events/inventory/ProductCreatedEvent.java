package com.fahdkrachel.commonapi.events.inventory;

import com.fahdkrachel.commonapi.enumirations.ProductStatus;
import java.math.BigDecimal;

public record ProductCreatedEvent(
        String productId,
        String name,
        BigDecimal price,
        int stock,
        ProductStatus status,
        String categoryId) {
}
