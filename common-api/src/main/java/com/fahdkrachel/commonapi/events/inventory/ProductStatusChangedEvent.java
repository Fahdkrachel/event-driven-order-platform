package com.fahdkrachel.commonapi.events.inventory;

import com.fahdkrachel.commonapi.enumirations.ProductStatus;

public record ProductStatusChangedEvent(String productId, ProductStatus status) {
}
