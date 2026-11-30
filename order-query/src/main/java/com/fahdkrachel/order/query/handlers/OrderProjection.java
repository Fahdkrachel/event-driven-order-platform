package com.fahdkrachel.order.query.handlers;

import com.fahdkrachel.commonapi.events.order.OrderCreatedEvent;
import com.fahdkrachel.commonapi.events.order.OrderStatusChangedEvent;
import com.fahdkrachel.commonapi.order.OrderLineData;
import com.fahdkrachel.order.query.entity.Order;
import com.fahdkrachel.order.query.entity.OrderLine;
import com.fahdkrachel.order.query.entity.ProcessedOrderEvent;
import com.fahdkrachel.order.query.repository.OrderRepository;
import com.fahdkrachel.order.query.repository.OrderLineRepository;
import com.fahdkrachel.order.query.repository.ProcessedOrderEventRepository;
import java.util.List;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.eventhandling.ResetHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
public class OrderProjection {
    private final OrderRepository orders;
    private final ProcessedOrderEventRepository processed;
    private final OrderLineRepository orderLines;
    public OrderProjection(OrderRepository orders, ProcessedOrderEventRepository processed, OrderLineRepository orderLines) {
        this.orders = orders; this.processed = processed; this.orderLines = orderLines;
    }

    @EventHandler(payloadType = OrderCreatedEvent.class)
    public void onCreated(EventMessage<OrderCreatedEvent> message) {
        if (!claim(message)) return;
        OrderCreatedEvent event = message.getPayload();
        Order order = Order.builder().id(event.orderId()).customerId(event.customerId()).orderDate(event.orderDate())
                .deliveryDate(event.deliveryDate()).deliveryAddress(event.deliveryAddress()).status(event.status())
                .totalAmount(event.totalAmount()).build();
        List<OrderLine> lines = event.lines().stream().map(line -> toEntity(line, order)).toList();
        order.getLines().addAll(lines);
        orders.save(order);
    }

    @EventHandler(payloadType = OrderStatusChangedEvent.class)
    public void onStatusChanged(EventMessage<OrderStatusChangedEvent> message) {
        if (!claim(message)) return;
        OrderStatusChangedEvent event = message.getPayload();
        orders.findById(event.orderId()).ifPresent(order -> orders.save(order.toBuilder().status(event.status()).build()));
    }

    @ResetHandler
    public void reset() {
        processed.deleteAllInBatch();
        orderLines.deleteAllInBatch();
        orders.deleteAllInBatch();
    }

    private boolean claim(EventMessage<?> message) {
        if (processed.existsById(message.getIdentifier())) return false;
        processed.saveAndFlush(new ProcessedOrderEvent(message.getIdentifier()));
        return true;
    }

    private OrderLine toEntity(OrderLineData line, Order order) {
        return OrderLine.builder().id(line.id()).order(order).productId(line.productId()).quantity(line.quantity())
                .unitPrice(line.unitPrice()).discount(line.discount()).build();
    }
}
