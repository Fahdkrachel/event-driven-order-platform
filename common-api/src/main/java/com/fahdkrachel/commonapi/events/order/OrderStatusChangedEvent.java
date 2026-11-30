package com.fahdkrachel.commonapi.events.order;

import com.fahdkrachel.commonapi.enumirations.OrderStatus;
import java.time.LocalDateTime;

public record OrderStatusChangedEvent(
        String orderId,
        OrderStatus previousStatus,
        OrderStatus status,
        LocalDateTime changedAt) {
}
