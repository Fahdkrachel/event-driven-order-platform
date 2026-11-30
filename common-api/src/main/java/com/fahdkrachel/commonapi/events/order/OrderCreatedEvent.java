package com.fahdkrachel.commonapi.events.order;

import com.fahdkrachel.commonapi.enumirations.OrderStatus;
import com.fahdkrachel.commonapi.order.OrderLineData;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderCreatedEvent(
        String orderId,
        LocalDateTime orderDate,
        LocalDateTime deliveryDate,
        String deliveryAddress,
        OrderStatus status,
        String customerId,
        List<OrderLineData> lines,
        BigDecimal totalAmount) {
}
